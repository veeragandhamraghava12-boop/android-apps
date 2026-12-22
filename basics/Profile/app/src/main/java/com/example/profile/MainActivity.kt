package com.example.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

 class MainActivity : AppCompatActivity() {

     private val recyclerView : RecyclerView by lazy { findViewById(R.id.rvProfile) }
    private val profileAdapter =  ProfileAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setUpRecyclerView()
        fetchProfiles()
    }

    private fun setUpRecyclerView()
    {
        recyclerView.adapter = profileAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

    }

    private fun fetchProfiles()
    {
    val retrofit = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()


    val service = retrofit.create(ProfileServices::class.java)

        service.getProfiles().enqueue(object  : Callback<List<Profile>> {
            override fun onResponse(call: Call<List<Profile>>, response: Response<List<Profile>>) {
             if(response.isSuccessful)
             {
                 response.body()?.let {
                     profileAdapter.setProfiles(it)
                 }
             }
                else{
                    showError("Error : ${response.message()}")
             }

            }

            override fun onFailure(call: Call<List<Profile>>, t: Throwable) {
                  showError("Failure:${t.message}")
                              }
        })
    }
    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
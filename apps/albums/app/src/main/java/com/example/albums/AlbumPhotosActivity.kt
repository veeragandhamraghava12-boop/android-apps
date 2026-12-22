package com.example.albums

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AlbumPhotosActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView

    // Adjust the adapter initialization to include click listener logic
    private lateinit var adapter: PhotoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_album_photos)

        recyclerView = findViewById(R.id.photoRecyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // Initialize the adapter with a lambda that receives a photo and starts FullSizePhotoActivity
        adapter = PhotoAdapter { photo ->
            // Create an Intent to start FullSizePhotoActivity with photo details
            val intent = Intent(this, FullSizePhotoActivity::class.java).apply {
                putExtra("PHOTO_URL", photo.url) // Assuming the Photo model has a 'url' property
                putExtra("PHOTO_TITLE", photo.title) // Assuming the Photo model has a 'title' property
            }
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        val albumId = intent.getIntExtra("ALBUM_ID", -1)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(PhotoService::class.java)
        val call = service.getPhotos(albumId)

        call.enqueue(object : Callback<List<Photo>> {
            override fun onResponse(call: Call<List<Photo>>, response: Response<List<Photo>>) {
                if (response.isSuccessful) {
                    val photos = response.body()
                    photos?.let {
                        adapter.setPhotos(it)
                    }
                }
            }

            override fun onFailure(call: Call<List<Photo>>, t: Throwable) {
                t.printStackTrace()
            }
        })
    }
}

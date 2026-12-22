package com.example.jsonrecycler

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvJson=findViewById<RecyclerView>(R.id.rvJson)

        val jsonString=""" 
            [
              {
                "name": "John Doe",
                "email": "john@example.com"
              },
              {
                "name": "Jane Doe",
                "email": "jane@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              },
               {
                "name": "John Doe",
                "email": "john@example.com"
              }
              
            ]    
        """.trimIndent()
        val gson=Gson()
        val listType = object : TypeToken<List<Json>>(){}.type
        val jsonList:List<Json> = gson.fromJson(jsonString,listType)
        val adapter = JsonAdapter(jsonList)
        rvJson.layoutManager = LinearLayoutManager(this)
        rvJson.adapter = adapter

    }
}
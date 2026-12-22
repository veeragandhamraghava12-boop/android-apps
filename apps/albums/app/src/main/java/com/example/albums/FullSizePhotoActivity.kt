package com.example.albums

import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import com.squareup.picasso.Picasso
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
class FullSizePhotoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_full_size_photo)

        val photoUrl = intent.getStringExtra("PHOTO_URL")
        val photoTitle = intent.getStringExtra("PHOTO_TITLE")

        val imageView = findViewById<ImageView>(R.id.fullSizePhotoImageView)
        val titleTextView = findViewById<TextView>(R.id.photoTitleTextView)

        titleTextView.text = photoTitle

        Picasso.get()
            .load(photoUrl)
            .into(imageView)
    }
}

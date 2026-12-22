package com.example.implicitintents

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnUpload=findViewById<Button>(R.id.btnUpload)
        val ivPhoto=findViewById<ImageView>(R.id.ivPhoto)

        val getContent=registerForActivityResult(ActivityResultContracts.GetContent()){
            uri :Uri? ->

            if(uri!=null)
            {
                ivPhoto.setImageURI(uri)
            }
        }
        btnUpload.setOnClickListener {

            getContent.launch(/* input = */ "image/*")
        }


    }
}
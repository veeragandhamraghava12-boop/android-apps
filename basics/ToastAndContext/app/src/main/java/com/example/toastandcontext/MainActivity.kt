package com.example.toastandcontext

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnToast=findViewById<Button>(R.id.btnToast)
//        val inflater=layoutInflater
//        val layout=inflater.inflate(R.layout.custom_toast,null)
         btnToast.setOnClickListener {

           view ->  Snackbar.make(view ,"Demo Snack Bar",Snackbar.LENGTH_LONG).show()
         }


    }
}
package com.example.edittext

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btnAdd=findViewById<Button>(R.id.btnAdd)
        val etFirstNumber=findViewById<EditText>(R.id.etFirstNumber)
        val etSecoundNumber=findViewById<EditText>(R.id.etSecoundNumber)
        val tvResult=findViewById<TextView>(R.id.tvResult)
        var Result=0

        btnAdd.setOnClickListener {

            Result=etFirstNumber.text.toString().toInt() + etSecoundNumber.text.toString().toInt()
            tvResult.text="$Result"


        }
    }
}
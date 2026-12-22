package com.example.explicitintents

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName=findViewById<EditText>(R.id.etName).text.toString()
        val etAge=findViewById<EditText>(R.id.etAge).text.toString().toIntOrNull() ?:90
        val etCountry=findViewById<EditText>(R.id.etCountry).toString()
        val btnApply=findViewById<Button>(R.id.btnApply)
        btnApply.setOnClickListener {

//            Intent(this,SecondActivity::class.java).also {
//
//                it.putExtra("Extra_Name",etName)
//                it.putExtra("Extra_Age",etAge)a
//                it.putExtra("Extra_Country",etCountry)
//                Log.d("this","$etAge,$etName,$etCountry")
//                startActivity(it)
//
//            }
            val intent = Intent(Intent.ACTION_SEND).apply {

                type = "text/plain"
                putExtra(Intent.EXTRA_EMAIL, arrayOf("someone@example.com"))
                putExtra(Intent.EXTRA_SUBJECT, "This is my subject")
                putExtra(Intent.EXTRA_TEXT, "This is the content of my email")

            }
            if(intent.resolveActivity(packageManager)!=null)
            {
                startActivity(intent)
            }
        }
    }
}
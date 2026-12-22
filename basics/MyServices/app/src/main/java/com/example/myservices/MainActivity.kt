package com.example.myservices

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val tvResults=findViewById<TextView>(R.id.tvResults)


        findViewById<Button>(R.id.btnStart).setOnClickListener {

            Intent(this,MyService::class.java).also {

                startService(it)
                tvResults.text = "Service Running"

            }
        }
        findViewById<Button>(R.id.btnStop).setOnClickListener {

            Intent(this,MyService::class.java).also {

                stopService(it)
               tvResults.text = "Service Stopped"

            }
        }
        findViewById<Button>(R.id.btnData).setOnClickListener {

            Intent(this,MyService::class.java).also {
                val dataString = findViewById<EditText>(R.id.etData).text.toString()
                it.putExtra("EXTRA_DATA",dataString)
                startService(it)

            }
        }
    }
}
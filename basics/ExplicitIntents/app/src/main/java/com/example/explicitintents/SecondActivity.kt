package com.example.explicitintents

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val name=intent.getStringExtra("Extra_Name")?:"Unknown"
        val age=intent.getIntExtra("Extra_Age",90)
        val country=intent.getStringExtra("Extra_Country")?:"Unknown"

        val etResult=findViewById<TextView>(R.id.etSecond)

        val result="$name is $age years old lived in $country"
         etResult.text = result


    }
}
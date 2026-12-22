package com.example.fragments

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val fLayout = R.id.flFragment
        val first = FragmentFirst()
        val secound = FragmentSecond()
        val btnFirst=findViewById<Button>(R.id.btnFirstFragment)
        val btnSecond=findViewById<Button>(R.id.btnSecondFragment)
        supportFragmentManager.beginTransaction().apply {

            replace(fLayout,first)
            commit()

        }

        btnFirst.setOnClickListener {

            supportFragmentManager.beginTransaction().apply {

                replace(fLayout,first)
                addToBackStack(null)
                commit()

            }
        }
        btnSecond.setOnClickListener {

            supportFragmentManager.beginTransaction().apply {

                replace(fLayout,secound)
                addToBackStack(null)
                commit()

            }
        }
    }



}
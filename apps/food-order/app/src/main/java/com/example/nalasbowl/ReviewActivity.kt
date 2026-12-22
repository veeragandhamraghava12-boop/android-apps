package com.example.nalasbowl

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class ReviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)
        val selectedItems = intent.getStringArrayListExtra("selected") ?: arrayListOf()
        findViewById<TextView>(R.id.selectedItemsTextView).text = selectedItems.joinToString(separator = "\n")
    }
}
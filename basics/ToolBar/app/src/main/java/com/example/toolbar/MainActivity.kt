package com.example.toolbar

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.app_bar_menu,menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.miCloseApp -> finish()
            R.id.miFeedBack -> Toast.makeText(this,"Feed Back",Toast.LENGTH_SHORT).show()
            R.id.miLike -> Toast.makeText(this,"Like",Toast.LENGTH_SHORT).show()
            R.id.miSettings -> Toast.makeText(this,"Settings",Toast.LENGTH_SHORT).show()
            R.id.miContact -> Toast.makeText(this,"Contact",Toast.LENGTH_LONG).show()
        }
        return true
    }
}
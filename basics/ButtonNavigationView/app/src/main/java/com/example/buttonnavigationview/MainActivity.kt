package com.example.buttonnavigationview

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val first=FirstFragment()
        val second=SecoundFragment()
        val third=ThirdFragment()

        setFragment(first)

      val  bottomNavigationView =findViewById<BottomNavigationView>(R.id.bottomNavigationView)
         bottomNavigationView.setOnItemSelectedListener {
             when (it.itemId) {
                R.id.miHome -> setFragment(first)
                 R.id.miMessages-> setFragment(second)
                R.id.miProfile  -> setFragment(third)
             }
             true
         }

    }

    private fun setFragment(fragment:  Fragment) {

        supportFragmentManager.beginTransaction().apply {
            replace(R.id.flFragment,fragment)
            addToBackStack(null)
            commit()

        }

    }
}
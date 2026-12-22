package com.example.sharedpreferences

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val sharedPref = getSharedPreferences("myPref" , MODE_PRIVATE)
        val editor = sharedPref.edit()
        val etName=findViewById<EditText>(R.id.etName)
        val etAge=findViewById<EditText>(R.id.etAge)
        val cbAdult=findViewById<CheckBox>(R.id.cbAdult)


        findViewById<Button>(R.id.btnSave).setOnClickListener {

            val name = etName.text.toString()
            val age = etAge.text.toString().toInt()
            val isAdult1 = cbAdult.isChecked

            editor.apply {

                putString("name", name)
                putInt("age", age)
                putBoolean("isAdult", isAdult1)
                apply() // commit()
            }
        }
            findViewById<Button>(R.id.btnLoad).setOnClickListener {

                val name = sharedPref.getString("name",null)
                val age = sharedPref.getInt("age",0)
                val isAdult = sharedPref.getBoolean("isAdult",false )

                etName.setText(name)
                etAge.setText(age.toString())
                cbAdult.isChecked=isAdult




            }

    }
}
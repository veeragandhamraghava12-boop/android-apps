package com.example.checkboxandradiobuttons

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnOrder=findViewById<Button>(R.id.btnOrder)
        val rgMeat=findViewById<RadioGroup>(R.id.rMeat)
        val cbOnion=findViewById<CheckBox>(R.id.cbOnions)
        val cbPickels=findViewById<CheckBox>(R.id.cbPickels)
        val cbCheese=findViewById<CheckBox>(R.id.cbCheese)
        val tvResult=findViewById<TextView>(R.id.tvResults)

        btnOrder.setOnClickListener {

            val checkedMeatRadioButton = rgMeat.checkedRadioButtonId
            val meat=findViewById<RadioButton>(checkedMeatRadioButton)
            val cheese=cbCheese.isChecked
            val Onion=cbOnion.isChecked
            val pickels=cbPickels.isChecked
            val tvOutput:String="You Order a Burger with :\n"+
                    "${meat.text}"+
                    (if(cheese) "\nCheese" else "") +
                    (if(Onion)  "\nOnion"  else "") +
                    (if(pickels) "\nPickels" else "")
            tvResult.text=tvOutput


        }






    }
}
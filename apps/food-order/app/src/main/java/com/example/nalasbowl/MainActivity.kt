package com.example.nalasbowl

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var allItems: Map<String, Double>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnReview=findViewById<Button>(R.id.btReview)
        val btnOrder=findViewById<Button>(R.id.btOrder)

         val toppings = resources.getStringArray(R.array.Toppings).map { it.trim().lowercase() }.associateWith { 3.50 }
         val grains = resources.getStringArray(R.array.Grains).map { it.trim().lowercase() }.associateWith { 3.50 }
         val dipsbread = resources.getStringArray(R.array.DipsBreads).map { it.trim().lowercase() }.associateWith { 2.50 }
         val dressings = resources.getStringArray(R.array.Dressings).map { it.trim().lowercase() }.associateWith { 1.50 }
         val drinks = resources.getStringArray(R.array.Drinks).map { it.trim().lowercase() }.associateWith { 1.00 }
         val bowlPitha = mapOf("bowl" to 5.0 ,"pitha" to 4.50)
         val protein = mapOf("chicken" to 3.50 ,"beef" to 3.50 ,"lamb" to 3.50 ,"panner" to 3.50 ,"sweetpotato" to 3.50)

         allItems= toppings + grains + dipsbread + dressings + drinks + bowlPitha + protein
        for((item,price) in allItems)
        {
            println("$item:$price")
        }
        btnReview.setOnClickListener {
            reviewOrder()
        }
        btnOrder.setOnClickListener {
            order()
        }
    }
     private fun order() {
        val selectedItems = getSeclectedItems()

         for((item,price) in selectedItems)
         {
             println("$item:$price")
         }
        val totalPrice = selectedItems.values.sum()

        Toast.makeText(this, "Total Price: $$totalPrice. We received your order!", Toast.LENGTH_LONG).show()

    }

    private fun reviewOrder() {
        val selectedItems= getSeclectedItems()
        val intent=Intent(this,ReviewActivity::class.java)
        intent.putExtra("selected",ArrayList(selectedItems.keys))
        startActivity(intent)
    }

    private fun getSeclectedItems(): Map<String,Double> {
        val spToppings=findViewById<Spinner>(R.id.spToppings)
        val spDipsBread=findViewById<Spinner>(R.id.spDipsBreads)
        val spRice=findViewById<Spinner>(R.id.spRice)
        val spDrinks=findViewById<Spinner>(R.id.spDrinks)
        val spDressings=findViewById<Spinner>(R.id.spoDressings)

        val selectedItems = mutableMapOf<String, Double>()

        if(findViewById<RadioButton>(R.id.rbBowl).isChecked) selectedItems["Bowl"] = allItems.getValue("bowl")
        if(findViewById<RadioButton>(R.id.rbPitha).isChecked) selectedItems["Pitha"] = allItems.getValue("pitha")
        if(findViewById<CheckBox>(R.id.cbBeef).isChecked) selectedItems["Beef"] = allItems.getValue("beef")
        if(findViewById<CheckBox>(R.id.cbLamb).isChecked) selectedItems["Lamb"] = allItems.getValue("lamb")
        if(findViewById<CheckBox>(R.id.cbChicken).isChecked) selectedItems["Chicken"] = allItems.getValue("chicken")
        if(findViewById<CheckBox>(R.id.cbPanner).isChecked) selectedItems["Panner"] = allItems.getValue("panner")
        if(findViewById<CheckBox>(R.id.cbLamb).isChecked) selectedItems["SweetPotato"] = allItems.getValue("sweetpotato")

         spToppings.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
             override fun onItemSelected(
                 parent: AdapterView<*>?,
                 view: View?,
                 position: Int,
                 id: Long
             ) {
                 val selectedItemKey = parent?.getItemAtPosition(position).toString().trim().lowercase() // Ensure consistent case handling
                 allItems[selectedItemKey]?.let { value ->
                     selectedItems[selectedItemKey] = value
                 } ?: println("$selectedItemKey not there")
               //  selectedItems[selectedItemKey] = allItems.getValue(selectedItemKey.lowercase())

             }

             override fun onNothingSelected(parent: AdapterView<*>?) {

             }

         }
        spDressings.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItemKey = parent?.getItemAtPosition(position).toString().trim()

                selectedItems[selectedItemKey] = allItems.getValue(selectedItemKey.lowercase())            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

        }
        spDipsBread.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItemKey = parent?.getItemAtPosition(position).toString().trim()

                selectedItems[selectedItemKey] = allItems.getValue(selectedItemKey.lowercase())
                println(selectedItemKey.lowercase())
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

        }
        spRice.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItemKey = parent?.getItemAtPosition(position).toString().trim()

                selectedItems[selectedItemKey] = allItems.getValue(selectedItemKey.lowercase())
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

        }
        spDrinks.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItemKey = parent?.getItemAtPosition(position).toString().trim()

                selectedItems[selectedItemKey] = allItems.getValue(selectedItemKey.lowercase())
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

        }

        return  selectedItems






    }


}
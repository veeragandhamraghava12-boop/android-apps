package com.example.jsonrecycler

import android.content.ClipData.Item
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import java.util.zip.Inflater

class JsonAdapter(
     var jsonList: List<Json>
):RecyclerView.Adapter<JsonAdapter.JsonViewHolder>(){

    inner class JsonViewHolder(itemView: View) :RecyclerView.ViewHolder(itemView)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JsonViewHolder {

         val view = LayoutInflater.from(parent.context).inflate(R.layout.item_json,parent,false)
         return JsonViewHolder(view)
    }

    override fun getItemCount(): Int {
        return jsonList.size
    }

    override fun onBindViewHolder(holder: JsonViewHolder, position: Int) {

         holder.itemView.apply {
             val tvName=findViewById<TextView>(R.id.tvName)
             val tvGmail=findViewById<TextView>(R.id.tvMail)
             tvName.text=jsonList[position].name
             tvGmail.text=jsonList[position].email
             Log.d("EMAIL",""+jsonList[position].email)

         }

    }


}
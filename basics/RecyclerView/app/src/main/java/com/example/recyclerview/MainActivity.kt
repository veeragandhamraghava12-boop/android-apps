package com.example.recyclerview

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.LayoutManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val rvTodos=findViewById<RecyclerView>(R.id.rvTodos)
        val btnAdd=findViewById<Button>(R.id.btnAdd)
        val etText=findViewById<EditText>(R.id.etTodo)
        var todoList= mutableListOf(
            Todo("Java",false),
            Todo("Python",false),
            Todo("C",false),
            Todo("Kotlin",false),
            Todo("C#",false),
            Todo("Rxjava",false),
            Todo("Coroutines",true),
            Todo("Ruby",false)
        )
        val adapter = TodoAdapter(todoList)

        rvTodos.adapter = adapter
        rvTodos.layoutManager = LinearLayoutManager(this)
      btnAdd.setOnClickListener {

            val title = etText.text.toString()
            val todo=Todo(title,false)
            todoList.add(todo)
          //  adapter.notifyDataSetChanged()
            adapter.notifyItemInserted(todoList.size-1)
            etText.text.clear()
        }



    }
}
package com.akeel.listview

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val listView = findViewById<ListView>(R.id.listView)

        val taskList = arrayListOf<String>()
        taskList.add("wake Up at  am")
        taskList.add("Healthy BreakFast")
        taskList.add("Cold Shower")
        taskList.add("Going to College")
        taskList.add("Attend All classes in college")
        taskList.add("Do coding in college")
        taskList.add("Come back to home")
        taskList.add("Play cricket")

        val adapterForMyTaskList =
            ArrayAdapter(this, android.R.layout.simple_list_item_activated_1, taskList)
        listView.adapter = adapterForMyTaskList

        listView.setOnItemClickListener { adapterView, view, i, l ->

            val text = "Clicked on Item:" + (view as TextView).text.toString()
            Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
        }
    }
}
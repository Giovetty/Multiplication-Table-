package com.example.multiplicationtable

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //added variables to UI elements
        val multiplyButton= findViewById<Button>(R.id.multiplyButton)
        val multipliText= findViewById<TextView>(R.id.multipliText)
        val numberInput= findViewById<EditText>(R.id.numberInput)
        val tableDisplayText= findViewById<TextView>(R.id.tableDisplayText)

        // added code when button is clicked
        multiplyButton.setOnClickListener {
            //created an explicit intent to switches between pages
            val intent= Intent(this, TableDisplay::class.java)
            // transferring data for the number input from main page to the table display page
            intent.putExtra("numberInput",
                numberInput.text.toString())
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
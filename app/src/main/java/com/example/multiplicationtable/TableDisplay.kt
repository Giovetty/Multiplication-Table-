package com.example.multiplicationtable

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TableDisplay : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_table_display)
        //assigning data from main page to variables
        val bundle: Bundle? = intent.extras
        //getting the number entered by the user as a string
        val tableString: String? =bundle?.getString("numberInput")
        //converting the string back into a number ready for multiplication
        val numberInput= tableString!!.toInt()
        //display the heading so we can see the value in action
        val tableDisplayText= findViewById<TextView>(R.id.tableDisplayText)
        //add two new lines
        var timesDisplay: String ="$numberInput x table\n\n"

        //created counter for while loop
        var counter=1

        //added loop to generate multiplication table from 1-20
       while (counter<=20){
           val answer = numberInput * counter
           /* display as:
           5 x tables

           5 x 1 = 5
            */
           timesDisplay += "$numberInput x $counter =${answer}\n"
           //example: user enter 5 and counter is 5, then 5x5 = 25(answer)
           counter++
       }
        //// displaying the number the user entered on the second page
            tableDisplayText.text= timesDisplay

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
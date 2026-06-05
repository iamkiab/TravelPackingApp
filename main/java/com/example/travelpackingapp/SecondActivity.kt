package com.example.travelpackingapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val btnDisplay = findViewById<Button>(R.id.btnDisplay)
        val btnQuantity = findViewById<Button>(R.id.btnQuantity)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val txtOutput = findViewById<TextView>(R.id.txtOutput)

        // Button to display the full packing list
        btnDisplay.setOnClickListener {
            if (MainActivity.packingList.isEmpty()) {
                txtOutput.text = "The packing list is currently empty. Go back and add some items!"
                Toast.makeText(this, "No items to show", Toast.LENGTH_SHORT).show()
            } else {
                val sb = StringBuilder()
                sb.append("--- Full Packing List ---\n\n")
                for (item in MainActivity.packingList) {
                    sb.append("Item: ${item.name}\n")
                    sb.append("Category: ${item.category}\n")
                    sb.append("Quantity: ${item.quantity}\n")
                    sb.append("Comments: ${item.comments}\n")
                    sb.append("----------------------------\n")
                }
                txtOutput.text = sb.toString()
                Log.d("PACKING_APP", "Displayed full packing list")
            }
        }

        // Button to display items with 2 or more quantities
        btnQuantity.setOnClickListener {
            if (MainActivity.packingList.isEmpty()) {
                txtOutput.text = "List is empty. Please add items first."
                Toast.makeText(this, "Empty list", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val filteredList = MainActivity.packingList.filter { it.quantity >= 2 }
            
            if (filteredList.isEmpty()) {
                txtOutput.text = "No items found with a quantity of 2 or more."
                Toast.makeText(this, "No matching items", Toast.LENGTH_SHORT).show()
            } else {
                val sb = StringBuilder()
                sb.append("--- Items with Quantity >= 2 ---\n\n")
                for (item in filteredList) {
                    sb.append("• ${item.name} (${item.quantity})\n")
                }
                txtOutput.text = sb.toString()
                Log.d("PACKING_APP", "Displayed items with quantity >= 2")
            }
        }

        // Return to main screen
        btnBack.setOnClickListener {
            finish() // Closes this activity and returns to MainActivity
        }
    }
}

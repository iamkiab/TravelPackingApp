package com.example.travelpackingapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Data class to store packing item details
data class PackingItem(
    val name: String,
    val category: String,
    val quantity: Int,
    val comments: String
)

class MainActivity : AppCompatActivity() {

    companion object {
        // Shared list across activities
        val packingList = arrayListOf(
            PackingItem("T-shirt and pants", "Clothing", 5, "Comfortable for travel."),
            PackingItem("Toothbrush", "Toiletries", 1, "Essential for hygiene."),
            PackingItem("Shoes", "Clothing", 2, "Walking and smart Casual."),
            PackingItem("Passport", "Documents", 1, "Don't forget this!")
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Use standard layout inflation
        setContentView(R.layout.activity_main)

        Log.d("PACKING_APP", "MainActivity created")

        val edtItem = findViewById<EditText>(R.id.edtItem)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComments = findViewById<EditText>(R.id.edtComments)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSecond = findViewById<Button>(R.id.btnSecond)
        val btnExit = findViewById<Button>(R.id.btnExit)

        // Handle Add Item
        btnAdd.setOnClickListener {
            Log.d("PACKING_APP", "Add button clicked")
            val name = edtItem.text.toString().trim()
            val category = edtCategory.text.toString().trim()
            val qtyText = edtQuantity.text.toString().trim()
            val comments = edtComments.text.toString().trim()

            if (name.isEmpty() || category.isEmpty() || qtyText.isEmpty() || comments.isEmpty()) {
                Toast.makeText(this, getString(R.string.msg_fill_fields), Toast.LENGTH_SHORT).show()
                Log.d("PACKING_APP", "Validation failed: empty fields")
            } else {
                try {
                    val quantity = qtyText.toInt()
                    packingList.add(PackingItem(name, category, quantity, comments))
                    
                    Toast.makeText(this, getString(R.string.msg_item_added), Toast.LENGTH_SHORT).show()
                    Log.d("PACKING_APP", "Item added: $name")

                    // Clear fields
                    edtItem.text.clear()
                    edtCategory.text.clear()
                    edtQuantity.text.clear()
                    edtComments.text.clear()
                    
                    edtItem.requestFocus()

                } catch (_: NumberFormatException) {
                    Toast.makeText(this, getString(R.string.msg_invalid_quantity), Toast.LENGTH_SHORT).show()
                    Log.d("PACKING_APP", "Validation failed: invalid quantity")
                }
            }
        }

        // Handle Navigation
        btnSecond.setOnClickListener {
            Log.d("PACKING_APP", "Moving to SecondActivity")
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        // Handle Exit
        btnExit.setOnClickListener {
            Log.d("PACKING_APP", "Exit button clicked")
            finishAffinity()
        }
    }
}

package com.example.packinglistapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "MainActivity"

        // Four parallel arrays to store packing list data
        val itemNames      = mutableListOf<String>()
        val itemCategories = mutableListOf<String>()
        val itemQuantities = mutableListOf<Int>()
        val itemComments   = mutableListOf<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.i(TAG, "MainActivity started")

        // Pre-load example data on first launch
        if (itemNames.isEmpty()) {
            loadExampleData()
        }

        val btnAddItem: Button  = findViewById(R.id.btnAddItem)
        val btnViewList: Button = findViewById(R.id.btnViewList)
        val btnExit: Button     = findViewById(R.id.btnExit)

        btnAddItem.setOnClickListener {
            Log.d(TAG, "Add to Packing List button clicked")
            showAddItemDialog()
        }

        btnViewList.setOnClickListener {
            Log.d(TAG, "Navigating to SecondActivity")
            startActivity(Intent(this, SecondActivity::class.java))
        }

        btnExit.setOnClickListener {
            Log.d(TAG, "Exit button clicked")
            finishAffinity()
        }
    }

    /** Pre-loads the four parallel arrays with example data */
    private fun loadExampleData() {
        itemNames.addAll(listOf("T-Shirts and Pants", "Toothbrush", "Shoes", "Passport"))
        itemCategories.addAll(listOf("Clothing", "Toiletries", "Clothing", "Documents"))
        itemQuantities.addAll(listOf(5, 1, 2, 1))
        itemComments.addAll(listOf("Comfortable for travel", "Essential for hygiene", "Walking and smart casual", "Don't forget this!"))
        Log.i(TAG, "Example data loaded: ${itemNames.size} items")
    }

    /** Shows an AlertDialog with input fields for a new packing item */
    private fun showAddItemDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_item, null)

        val etItemName: EditText = dialogView.findViewById(R.id.etItemName)
        val etCategory: EditText = dialogView.findViewById(R.id.etCategory)
        val etQuantity: EditText = dialogView.findViewById(R.id.etQuantity)
        val etComments: EditText = dialogView.findViewById(R.id.etComments)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Add Packing Item")
            .setView(dialogView)
            .setPositiveButton("Add", null)
            .setNegativeButton("Cancel") { d, _ -> d.dismiss() }
            .create()

        dialog.show()

        // Validate before closing dialog
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val name        = etItemName.text.toString().trim()
            val category    = etCategory.text.toString().trim()
            val quantityStr = etQuantity.text.toString().trim()
            val comments    = etComments.text.toString().trim()

            when {
                name.isEmpty() -> {
                    etItemName.error = "Item name is required"
                    Log.w(TAG, "Validation failed: empty name")
                }
                category.isEmpty() -> {
                    etCategory.error = "Category is required"
                    Log.w(TAG, "Validation failed: empty category")
                }
                quantityStr.isEmpty() -> {
                    etQuantity.error = "Quantity is required"
                    Log.w(TAG, "Validation failed: empty quantity")
                }
                else -> {
                    val qty = quantityStr.toIntOrNull()
                    if (qty == null || qty <= 0) {
                        etQuantity.error = "Enter a valid positive number"
                        Log.w(TAG, "Validation failed: invalid quantity '$quantityStr'")
                    } else {
                        // All valid — add to all four parallel arrays
                        itemNames.add(name)
                        itemCategories.add(category)
                        itemQuantities.add(qty)
                        itemComments.add(comments)
                        Log.i(TAG, "Item added: $name | $category | $qty | $comments")
                        Toast.makeText(this, "'$name' added!", Toast.LENGTH_SHORT).show()
                        dialog.dismiss()
                    }
                }
            }
        }
    }
}

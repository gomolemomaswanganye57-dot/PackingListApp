package com.example.packinglistapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "SecondActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        Log.i(TAG, "SecondActivity started - items in list: ${MainActivity.itemNames.size}")

        val tvResult: TextView          = findViewById(R.id.tvResult)
        val btnDisplayAll: Button       = findViewById(R.id.btnDisplayAll)
        val btnDisplayFiltered: Button  = findViewById(R.id.btnDisplayFiltered)
        val btnBack: Button             = findViewById(R.id.btnBack)

        // Show all items
        btnDisplayAll.setOnClickListener {
            Log.d(TAG, "Show All button clicked")
            tvResult.text = buildFullList()
        }

        // Show only items with quantity >= 2
        btnDisplayFiltered.setOnClickListener {
            Log.d(TAG, "Show Qty >= 2 button clicked")
            tvResult.text = buildFilteredList()
        }

        // Return to Screen One
        btnBack.setOnClickListener {
            Log.d(TAG, "Back button clicked")
            finish()
        }
    }

    /** Loops through all four parallel arrays and builds a full display string */
    private fun buildFullList(): String {
        if (MainActivity.itemNames.isEmpty()) {
            Log.w(TAG, "List is empty")
            return "No items yet. Go back and add some!"
        }

        val sb = StringBuilder()
        sb.appendLine("=== FULL PACKING LIST (${MainActivity.itemNames.size} items) ===\n")

        for (i in MainActivity.itemNames.indices) {
            sb.appendLine("Item     : ${MainActivity.itemNames[i]}")
            sb.appendLine("Category : ${MainActivity.itemCategories[i]}")
            sb.appendLine("Quantity : ${MainActivity.itemQuantities[i]}")
            sb.appendLine("Comments : ${MainActivity.itemComments[i]}")
            sb.appendLine("-------------------------------")
        }

        Log.i(TAG, "Displayed full list: ${MainActivity.itemNames.size} items")
        return sb.toString()
    }

    /** Loops through parallel arrays and only includes items where quantity >= 2 */
    private fun buildFilteredList(): String {
        if (MainActivity.itemNames.isEmpty()) {
            Log.w(TAG, "List is empty")
            return "No items yet. Go back and add some!"
        }

        val sb = StringBuilder()
        sb.appendLine("=== ITEMS WITH QUANTITY >= 2 ===\n")
        var count = 0

        for (i in MainActivity.itemNames.indices) {
            if (MainActivity.itemQuantities[i] >= 2) {
                sb.appendLine("Item     : ${MainActivity.itemNames[i]}")
                sb.appendLine("Category : ${MainActivity.itemCategories[i]}")
                sb.appendLine("Quantity : ${MainActivity.itemQuantities[i]}")
                sb.appendLine("Comments : ${MainActivity.itemComments[i]}")
                sb.appendLine("-------------------------------")
                count++
            }
        }

        if (count == 0) {
            Log.i(TAG, "No items with qty >= 2")
            return "No items have a quantity of 2 or more."
        }

        Log.i(TAG, "Filtered list: $count items with qty >= 2")
        return sb.toString()
    }
}

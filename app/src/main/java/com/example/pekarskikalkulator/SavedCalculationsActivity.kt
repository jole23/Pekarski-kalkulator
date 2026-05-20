package com.example.pekarskikalkulator

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class SavedCalculationsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saved_calculations)

        val calcManager = CalculationManager(this)
        val listView = findViewById<ListView>(R.id.listSavedCalcs)
        
        fun refreshList() {
            val saved = calcManager.getSavedCalculations()
            val sdf = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
            val displayList = saved.map { "${it.recipeName} (${it.amountKg} kg) - ${sdf.format(Date(it.date))}" }
            
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, displayList)
            listView.adapter = adapter
            
            listView.setOnItemClickListener { _, _, position, _ ->
                val calc = saved[position]
                AlertDialog.Builder(this)
                    .setTitle(calc.recipeName)
                    .setMessage(calc.resultText)
                    .setPositiveButton("Zatvori", null)
                    .setNegativeButton("Obriši") { _, _ ->
                        calcManager.deleteCalculation(calc.id)
                        refreshList()
                    }
                    .show()
            }
        }

        refreshList()
        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}

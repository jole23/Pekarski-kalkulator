package com.example.pekarskikalkulator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputKolicina = findViewById<EditText>(R.id.inputKolicina)
        val btnDalje = findViewById<Button>(R.id.btnDalje)
        val btnSaved = findViewById<Button>(R.id.btnSaved)
        val btnAddRecipe = findViewById<Button>(R.id.btnAddRecipe)

        btnDalje.setOnClickListener {
            val tekst = inputKolicina.text.toString()
            val kolicina = tekst.toDoubleOrNull()
            
            if (tekst.isEmpty()) {
                inputKolicina.error = "Molimo unesite količinu"
            } else if (kolicina == null) {
                inputKolicina.error = "Unesite ispravan broj"
            } else {
                val intent = Intent(this, RecipeSelectionActivity::class.java)
                intent.putExtra("KOLICINA", kolicina * 1000.0) // Skladištimo u gramima za unutrašnju logiku
                startActivity(intent)
            }
        }

        btnSaved.setOnClickListener {
            startActivity(Intent(this, SavedCalculationsActivity::class.java))
        }

        btnAddRecipe.setOnClickListener {
            startActivity(Intent(this, AddRecipeActivity::class.java))
        }
    }
}

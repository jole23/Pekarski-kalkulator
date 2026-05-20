package com.example.pekarskikalkulator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ResultActivity : AppCompatActivity() {

    private lateinit var resultString: String
    private var kolicinaG: Double = 0.0
    private lateinit var receptura: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        kolicinaG = intent.getDoubleExtra("KOLICINA", 1000.0)
        receptura = intent.getStringExtra("RECEPTURA") ?: "Nepoznato"

        val recipeManager = RecipeManager(this)
        val selectedRecipe = recipeManager.getRecipes().find { it.name == receptura }

        val rezultatView = findViewById<TextView>(R.id.textRezultat)
        resultString = if (selectedRecipe != null) {
            izracunajProporcionalno(selectedRecipe, kolicinaG)
        } else {
            "Receptura nije pronađena"
        }
        rezultatView.text = resultString

        findViewById<Button>(R.id.btnSaveCalc).setOnClickListener {
            val calcManager = CalculationManager(this)
            calcManager.saveCalculation(SavedCalculation(
                System.currentTimeMillis(),
                receptura,
                kolicinaG / 1000.0,
                resultString,
                System.currentTimeMillis()
            ))
            Toast.makeText(this, "Proračun sačuvan!", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnNoviUnos).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        findViewById<Button>(R.id.btnNovaVrsta).setOnClickListener {
            val intent = Intent(this, RecipeSelectionActivity::class.java)
            intent.putExtra("KOLICINA", kolicinaG)
            startActivity(intent)
        }
    }

    private fun izracunajProporcionalno(recipe: Recipe, ukupnaKolicinaG: Double): String {
        // Izračunavamo ukupnu težinu baze pretvarajući kg/l u g
        val sumaBaze = recipe.ingredients.sumOf { 
            when (it.unit.lowercase()) {
                "g" -> it.amountBase
                "kg", "l", "кг", "л" -> it.amountBase * 1000.0
                else -> 0.0 // Ostale jedinice (kom, kašika) ne računamo u težinu testa
            }
        }
        
        val faktor = ukupnaKolicinaG / sumaBaze

        val sb = StringBuilder()
        sb.append("Za ${String.format(Locale.US, "%.1f", ukupnaKolicinaG / 1000.0)} kg testa (${recipe.name}):\n\n")

        for (ing in recipe.ingredients) {
            val finalAmount = ing.amountBase * faktor
            val unit = ing.unit.lowercase()
            
            if (unit == "g" || unit == "kg" || unit == "l" || unit == "кг" || unit == "л") {
                // Pretvaramo sve u g za lakši prikaz
                val amountInG = if (unit == "kg" || unit == "l" || unit == "кг" || unit == "л") finalAmount * 1000.0 else finalAmount
                
                if (amountInG >= 1000) {
                    val displayUnit = if (unit == "l" || unit == "л") "l" else "kg"
                    sb.append("${ing.name}: ${String.format(Locale.US, "%.2f", amountInG / 1000.0)} $displayUnit\n")
                } else if (amountInG < 1.0) {
                    // Za veoma male količine poput Vitamina C (prikazujemo 2 decimale u gramima)
                    sb.append("${ing.name}: ${String.format(Locale.US, "%.2f", amountInG)} g\n")
                } else {
                    sb.append("${ing.name}: ${Math.round(amountInG)} g\n")
                }
            } else {
                sb.append("${ing.name}: ${String.format(Locale.US, "%.1f", finalAmount)} ${ing.unit}\n")
            }
        }
        return sb.toString()
    }
}

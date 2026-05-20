package com.example.pekarskikalkulator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddRecipeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_recipe)

        val nameEdit = findViewById<EditText>(R.id.editRecipeName)
        val ingredientsEdit = findViewById<EditText>(R.id.editIngredients)
        val saveBtn = findViewById<Button>(R.id.btnSaveRecipe)

        saveBtn.setOnClickListener {
            val name = nameEdit.text.toString()
            val ingredientsRaw = ingredientsEdit.text.toString()

            if (name.isEmpty() || ingredientsRaw.isEmpty()) {
                Toast.makeText(this, "Popunite sva polja", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val ingredients = ingredientsRaw.split("\n").filter { it.isNotBlank() }.map { line ->
                    val parts = line.split(":")
                    Ingredient(parts[0].trim(), parts[1].trim().toDouble(), parts[2].trim())
                }
                
                RecipeManager(this).addRecipe(Recipe(name, ingredients))
                Toast.makeText(this, "Recept sačuvan!", Toast.LENGTH_SHORT).show()
                finish()
            } catch (e: Exception) {
                Toast.makeText(this, "Format: Sastojak: Količina: Jedinica", Toast.LENGTH_LONG).show()
            }
        }
    }
}

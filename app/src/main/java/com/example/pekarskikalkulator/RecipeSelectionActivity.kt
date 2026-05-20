package com.example.pekarskikalkulator

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class RecipeSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_selection)

        val kolicina = intent.getDoubleExtra("KOLICINA", 1000.0)
        val listView = findViewById<ListView>(R.id.listRecepture)

        val recipes = RecipeManager(this).getRecipes()
        val recipeNames = recipes.map { it.name }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, recipeNames)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("KOLICINA", kolicina)
            intent.putExtra("RECEPTURA", recipeNames[position])
            startActivity(intent)
        }
    }
}

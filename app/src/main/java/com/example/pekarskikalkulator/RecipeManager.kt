package com.example.pekarskikalkulator

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class Ingredient(val name: String, val amountBase: Double, val unit: String)
data class Recipe(val name: String, val ingredients: List<Ingredient>)

class RecipeManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("Recipes", Context.MODE_PRIVATE)
    private val gson = Gson()

    private val defaultRecipes = listOf(
        Recipe("Beli hleb", listOf(
            Ingredient("Brašno T-500", 100.0, "kg"),
            Ingredient("Šećer", 4.0, "kg"),
            Ingredient("Ulje", 4.0, "kg"),
            Ingredient("Kvasac", 2.0, "kg"),
            Ingredient("So", 1.5, "kg"),
            Ingredient("Voda", 50.0, "l"),
            Ingredient("Aditiv", 0.5, "kg")
        )),
        Recipe("Raženi integralni hleb", listOf(
            Ingredient("Ražano integralno brašno", 300.0, "g"),
            Ingredient("Belo oštro brašno", 200.0, "g"),
            Ingredient("Voda", 300.0, "g"),
            Ingredient("Ulje", 4.0, "kašike"),
            Ingredient("Suvi kvasac", 1.0, "kom"),
            Ingredient("Šećer", 1.0, "kašičica"),
            Ingredient("So", 1.5, "kašičica")
        )),
        Recipe("Pica testo", listOf(
            Ingredient("Brašno tip 500", 1000.0, "g"),
            Ingredient("Voda", 600.0, "g"),
            Ingredient("So", 25.0, "g"),
            Ingredient("Kvasac", 10.0, "g"),
            Ingredient("Ulje", 30.0, "g")
        )),
        Recipe("Slani pivski štapići", listOf(
            Ingredient("Brašno T-400/T-600", 10.0, "kg"),
            Ingredient("Mleko", 4.0, "l"),
            Ingredient("So", 200.0, "g"),
            Ingredient("Mast", 500.0, "g"),
            Ingredient("Sladno brašno", 300.0, "g")
        )),
        Recipe("Vodeno pecivo", listOf(
            Ingredient("Brašno tip 400", 3.40, "kg"),
            Ingredient("Kvasac", 0.16, "kg"),
            Ingredient("So", 0.07, "kg"),
            Ingredient("Sladni ekstrakt", 0.06, "kg"),
            Ingredient("Voda (približno)", 2.0, "l")
        )),
        Recipe("Kifle sa mlekom", listOf(
            Ingredient("Brašno tip 400", 3.20, "kg"),
            Ingredient("Šećer", 0.16, "kg"),
            Ingredient("Margarin", 0.07, "kg"),
            Ingredient("Kvasac", 0.10, "kg"),
            Ingredient("Sladni ekstrakt", 0.05, "kg"),
            Ingredient("So", 0.06, "kg"),
            Ingredient("Mleko", 0.80, "l"),
            Ingredient("Voda (približno)", 1.2, "l"),
            Ingredient("Vitamin C", 0.16, "g")
        ))
    )

    fun getRecipes(): List<Recipe> {
        val saved = prefs.getString("custom_recipes", null)
        return if (saved != null) {
            val type = object : TypeToken<List<Recipe>>() {}.type
            defaultRecipes + gson.fromJson<List<Recipe>>(saved, type)
        } else {
            defaultRecipes
        }
    }

    fun addRecipe(recipe: Recipe) {
        val current = getRecipes().filter { r -> defaultRecipes.none { it.name == r.name } }.toMutableList()
        current.add(recipe)
        prefs.edit().putString("custom_recipes", gson.toJson(current)).apply()
    }
}

package com.example.pekarskikalkulator

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class SavedCalculation(val id: Long, val recipeName: String, val amountKg: Double, val resultText: String, val date: Long)

class CalculationManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("Calculations", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveCalculation(calc: SavedCalculation) {
        val current = getSavedCalculations().toMutableList()
        current.add(0, calc) // Add to top
        prefs.edit().putString("saved_list", gson.toJson(current)).apply()
    }

    fun getSavedCalculations(): List<SavedCalculation> {
        val saved = prefs.getString("saved_list", null) ?: return emptyList()
        val type = object : TypeToken<List<SavedCalculation>>() {}.type
        return gson.fromJson(saved, type)
    }

    fun deleteCalculation(id: Long) {
        val current = getSavedCalculations().filter { it.id != id }
        prefs.edit().putString("saved_list", gson.toJson(current)).apply()
    }
}

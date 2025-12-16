package com.roadbite.app.data

import android.content.Context
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader

data class MenuItem(
    val id: String,
    val name: String,
    val type: String,
    val price: Double,
    val keywords: List<String>
)

class MenuRepository(private val context: Context) {
    private val menuItems = mutableListOf<MenuItem>()

    fun loadMenu(restaurantId: String = "chick_fil_a") {
        try {
            val validId = if (restaurantId == "chick_fil_a") "chick_fil_a" else "chick_fil_a" // Safety fallback
            val inputStream = context.assets.open("menus/$validId.json")
            val reader = BufferedReader(InputStreamReader(inputStream))
            val jsonString = reader.readText()
            reader.close()

            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val keywordsJson = obj.getJSONArray("keywords")
                val keywords = mutableListOf<String>()
                for (j in 0 until keywordsJson.length()) {
                    keywords.add(keywordsJson.getString(j))
                }

                menuItems.add(
                    MenuItem(
                        id = obj.getString("id"),
                        name = obj.getString("name"),
                        type = obj.getString("type"),
                        price = obj.getDouble("price"),
                        keywords = keywords
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getAllItems(): List<MenuItem> = menuItems

    fun findItemByKeyword(text: String): MenuItem? {
        val lowerText = text.lowercase()
        // Simple heuristic: return item where keyword is found in text
        // Ideally we want longest match or exact match
        return menuItems.firstOrNull { item ->
            item.keywords.any { k -> lowerText.contains(k.lowercase()) }
        }
    }
}

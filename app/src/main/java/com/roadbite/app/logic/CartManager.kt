package com.roadbite.app.logic

import com.roadbite.app.data.MenuItem
import com.roadbite.app.data.MenuRepository

data class OrderItem(
    val menuItem: MenuItem,
    val quantity: Int = 1,
    val notes: String = ""
)

class CartManager {
    private val items = mutableListOf<OrderItem>()

    fun addItem(item: MenuItem) {
        // Check if exists? For simplified MVP just add new
        items.add(OrderItem(item))
    }

    fun getItems(): List<OrderItem> = items
    
    fun getTotal(): Double {
        return items.sumOf { it.menuItem.price * it.quantity }
    }
    
    fun clear() {
        items.clear()
    }
}

package com.roadbite.app

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template
import com.roadbite.app.data.MenuRepository
import com.roadbite.app.logic.CartManager
import com.roadbite.app.logic.DialogEngine

class MainScreen(carContext: CarContext) : Screen(carContext) {
    
    private val menuRepository = MenuRepository(carContext)
    private val cartManager = CartManager()
    private val dialogEngine = DialogEngine(menuRepository, cartManager)
    
    private var lastResponse = "Say 'Order Chick-fil-A' to start."

    init {
        menuRepository.loadMenu("chick_fil_a")
    }

    override fun onGetTemplate(): Template {
        val row = Row.Builder()
            .setTitle("Assistant Says:")
            .addText(lastResponse)
            .build()
            
        val cartText = if (cartManager.getItems().isEmpty()) {
            "Cart is empty"
        } else {
             "Cart: " + cartManager.getItems().joinToString { "${it.quantity}x ${it.menuItem.name}" }
        }

        val cartRow = Row.Builder()
            .setTitle("Current Order")
            .addText(cartText)
            .build()

        val pane = Pane.Builder()
            .addRow(row)
            .addRow(cartRow)
            .addAction(
                Action.Builder()
                    .setTitle("Simulate: 'Order Spicy Sandwich'")
                    .setOnClickListener { 
                         lastResponse = dialogEngine.processInput("I want a spicy sandwich")
                         invalidate() // Refresh screen
                    }
                    .build()
            )
             .addAction(
                Action.Builder()
                    .setTitle("Simulate: 'Checkout'")
                    .setOnClickListener { 
                         lastResponse = dialogEngine.processInput("Checkout")
                         invalidate()
                    }
                    .build()
            )
            .build()

        return PaneTemplate.Builder(pane)
            .setTitle("RoadBite Demo")
            .build()
    }
}

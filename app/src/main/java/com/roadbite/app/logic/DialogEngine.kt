package com.roadbite.app.logic

import com.roadbite.app.data.MenuRepository

class DialogEngine(private val menuRepository: MenuRepository, private val cartManager: CartManager) {
    
    sealed class DialogState {
        object Idle : DialogState()
        object Listening : DialogState()
        data class ConfirmingOrder(val item: String) : DialogState()
        object Processing : DialogState()
    }

    fun processInput(text: String): String {
        // Very basic mock NLU
        // 1. Identify intent (add to cart, checkout, list menu)
        // 2. Identify entities (menu items)
        
        val lowerText = text.lowercase()
        
        if (lowerText.contains("order") || lowerText.contains("i want") || lowerText.contains("get me")) {
            val foundItem = menuRepository.findItemByKeyword(lowerText)
            if (foundItem != null) {
                cartManager.addItem(foundItem)
                return "Added ${foundItem.name} to your cart. Anything else?"
            } else {
                return "I couldn't find that item on the menu."
            }
        } else if (lowerText.contains("menu")) {
            return "We have Chicken Sandwich, Spicy Sandwich, Nuggets, and Waffle Fries."
        } else if (lowerText.contains("checkout") || lowerText.contains("finish")) {
            val total = cartManager.getTotal()
            return "Your total is $%.2f. Driving to pickup window.".format(total)
        }
        
        return "I didn't catch that. You can say 'Order Chicken Sandwich'."
    }
}

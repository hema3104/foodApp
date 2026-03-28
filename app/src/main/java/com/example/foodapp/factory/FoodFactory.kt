package com.example.foodapp.factory

class FoodFactory {
    fun getFood(type: String): Food {
        return when (type) {
            "pizza" -> Pizza()
            "burger" -> Burger()
            else -> throw IllegalArgumentException("Unknown food")
        }
    }
}
package com.example.foodapp.facade

import com.example.foodapp.factory.FoodFactory
import com.example.foodapp.strategy.*

class FoodOrder {

    private val factory = FoodFactory()
    private val paymentContext = PaymentContext(UpiPayment())

    fun placeOrder(foodType: String, amount: Int): String {

        val food = factory.getFood(foodType)
        val foodMsg = food.prepare()

        paymentContext.setStrategy(CardPayment())
        val paymentMsg = paymentContext.makePayment(amount)

        return "$foodMsg\n$paymentMsg"
    }
}
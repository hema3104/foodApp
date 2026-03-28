package com.example.foodapp.strategy

class CardPayment : PaymentStrategy {
    override fun pay(amount: Int): String {
        return "Paid ₹$amount using Card"
    }
}
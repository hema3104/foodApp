package com.example.foodapp.strategy

class UpiPayment : PaymentStrategy {
    override fun pay(amount: Int): String {
        return "Paid ₹$amount using UPI"
    }
}
package com.example.foodapp.strategy

interface PaymentStrategy {
    fun pay(amount: Int): String
}
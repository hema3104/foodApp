package com.example.foodapp.strategy

class PaymentContext(private var strategy: PaymentStrategy) {

    fun setStrategy(strategy: PaymentStrategy) {
        this.strategy = strategy
    }

    fun makePayment(amount: Int): String {
        return strategy.pay(amount)
    }
}
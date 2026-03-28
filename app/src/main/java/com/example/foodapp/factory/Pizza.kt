package com.example.foodapp.factory

class Pizza : Food {
    override fun prepare(): String {
        return "Pizza is being prepared"
    }
}
package com.example.foodapp.factory

class Burger : Food {
    override fun prepare(): String {
        return "Burger is being prepared"
    }
}
package com.example.foodapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.foodapp.screens.HomeScreen
import com.example.foodapp.screens.OrderScreen

@Composable

fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(navController)
        }

        composable("order/{foodType}") { backStackEntry ->
            val foodType = backStackEntry.arguments?.getString("foodType") ?: "pizza"
            OrderScreen(foodType, navController)
        }
    }
}
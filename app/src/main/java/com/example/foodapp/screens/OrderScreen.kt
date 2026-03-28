package com.example.foodapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.foodapp.facade.FoodOrder
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderScreen(foodType: String, navController: NavController) {

    val facade = FoodOrder()

    var result by remember { mutableStateOf("Selected: $foodType") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Order Screen") },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Ordering: $foodType", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                result = facade.placeOrder(foodType, 200)
            }) {
                Text("Confirm Order")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(result)
        }
    }
}
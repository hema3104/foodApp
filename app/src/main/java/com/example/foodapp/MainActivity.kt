package com.example.foodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foodapp.factory.FoodFactory
import com.example.foodapp.strategy.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun FoodApp() {
    val factory = FoodFactory()
    val paymentContext = remember { PaymentContext(UpiPayment()) }

    var result by remember { mutableStateOf("Click button") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = {
            val food = factory.getFood("pizza")
            val foodMsg = food.prepare()

            paymentContext.setStrategy(CardPayment())
            val paymentMsg = paymentContext.makePayment(200)

            result = "$foodMsg\n$paymentMsg"
        }) {
            Text("Order Food")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(result)
    }
}
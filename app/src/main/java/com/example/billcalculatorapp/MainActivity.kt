package com.example.billcalculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BillCalculatorScreen()
        }
    }
}

@Composable
fun BillCalculatorScreen() {

    var name by remember { mutableStateOf("") }

    var billAmount by remember { mutableStateOf("") }

    var tipPercent by remember { mutableStateOf(10f) }

    var roundOff by remember { mutableStateOf(false) }

    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Smart Bill Calculator",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter Name") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = billAmount,
            onValueChange = { billAmount = it },
            label = { Text("Enter Bill Amount") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Tip Percentage: ${tipPercent.toInt()}%")

        Slider(
            value = tipPercent,
            onValueChange = { tipPercent = it },
            valueRange = 0f..30f
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text("Round Off")

            Switch(
                checked = roundOff,
                onCheckedChange = { roundOff = it }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (name.isEmpty() || billAmount.isEmpty()) {

                    result = "Please enter all fields"

                } else {

                    val amount = billAmount.toDouble()

                    var tip = amount * tipPercent / 100

                    if (roundOff) {
                        tip = tip.roundToInt().toDouble()
                    }

                    val total = amount + tip

                    result =
                        "Hello $name\nTip: $tip\nTotal: $total"
                }
            }
        ) {

            Text("Calculate")

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = result,
            fontSize = 20.sp
        )
    }
}
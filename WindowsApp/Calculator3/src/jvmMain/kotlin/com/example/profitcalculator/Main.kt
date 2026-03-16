package com.example.profitcalculator

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {

    Window(
        onCloseRequest = ::exitApplication,
        title = "Energy Profit Calculator"
    ) {
        MaterialTheme {
            App()
        }
    }
}

@Composable
fun App() {

    var power by remember { mutableStateOf("") }
    var sigma by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }

    val calculator = ProfitCalculator()

    Column(
        modifier = Modifier.fillMaxSize().padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Розрахунок енергетичного прибутку",
            style = MaterialTheme.typography.h5
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = power,
            onValueChange = { power = it },
            label = { Text("Середня потужність Pc (МВт)") }
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = sigma,
            onValueChange = { sigma = it },
            label = { Text("Похибка σ після (МВт)") }
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Вартість B (грн/МВт)") }
        )

        Spacer(Modifier.height(20.dp))

        Button(onClick = {

            try {

                val Pc = power.toDoubleOrNull() ?: 0.0
                val sigmaAfter = sigma.toDoubleOrNull() ?: 0.0
                val B = price.toDoubleOrNull() ?: 0.0

                val sigmaBefore = 1.0

                val deltaBefore = calculator.calculateDelta(Pc, sigmaBefore)
                val deltaAfter = calculator.calculateDelta(Pc, sigmaAfter)

                val profitBefore = calculator.calculateProfit(Pc, deltaBefore, B)
                val profitAfter = calculator.calculateProfit(Pc, deltaAfter, B)

                result = """
📈 Результати розрахунку

До вдосконалення (σ = %.2f МВт): %.2f тис. грн
Після вдосконалення (σ = %.2f МВт): %.2f тис. грн

Зміна прибутку: %.2f тис. грн
""".trimIndent().format(
                    sigmaBefore, profitBefore,
                    sigmaAfter, profitAfter,
                    profitAfter - profitBefore
                )

            } catch (e: Exception) {

                result = "Помилка введення даних"
            }

        }) {
            Text("Розрахувати")
        }

        Spacer(Modifier.height(20.dp))

        Text(result)
    }
}
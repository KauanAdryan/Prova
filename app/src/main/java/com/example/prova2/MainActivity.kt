package com.example.prova2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.prova2.viewmodel.TipViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: TipViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TipCalculatorScreen(viewModel)
        }
    }
}

@Composable
fun TipCalculatorScreen(viewModel: TipViewModel) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Amount", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = viewModel.amount,
            onValueChange = { viewModel.onAmountChange(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Digite o valor") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Custom Tip", style = MaterialTheme.typography.titleMedium)

        Slider(
            value = viewModel.customPercent.toFloat(),
            onValueChange = { viewModel.onPercentChange(it.toInt()) },
            valueRange = 0f..30f
        )

        Text("${viewModel.customPercent}%")

        Spacer(modifier = Modifier.height(16.dp))

        Text("Tip 15%: R$ ${"%.2f".format(viewModel.tip15)}")
        Text("Total 15%: R$ ${"%.2f".format(viewModel.total15)}")


        Spacer(modifier = Modifier.height(16.dp))

        Text("Tip Custom: R$ ${"%.2f".format(viewModel.tipCustom)}")
        Text("Total Custom: R$ ${"%.2f".format(viewModel.totalCustom)}")
    }
}
package com.example.prova2.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.prova2.model.TipCalculator

class TipViewModel : ViewModel() {

    private val calculator = TipCalculator()

    var amount by mutableStateOf("")
        private set

    var customPercent by mutableStateOf(18)
        private set

    var tip15 by mutableStateOf(0.0)
        private set

    var tipCustom by mutableStateOf(0.0)
        private set

    var total15 by mutableStateOf(0.0)
        private set

    var totalCustom by mutableStateOf(0.0)
        private set

    fun onAmountChange(value: String) {
        amount = value
        calculate()
    }

    fun onPercentChange(value: Int) {
        customPercent = value
        calculate()
    }

    private fun calculate() {
        val amountDouble = amount.toDoubleOrNull() ?: 0.0

        val tipFixed = calculator.calculateTip(amountDouble, 15)
        val tipCustomCalc = calculator.calculateTip(amountDouble, customPercent)

        tip15 = tipFixed
        tipCustom = tipCustomCalc

        total15 = calculator.calculateTotal(amountDouble, tipFixed)
        totalCustom = calculator.calculateTotal(amountDouble, tipCustomCalc)
    }
}
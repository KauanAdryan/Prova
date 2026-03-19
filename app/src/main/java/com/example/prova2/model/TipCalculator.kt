package com.example.prova2.model

class TipCalculator {

    fun calculateTip(amount: Double, percent: Int): Double {
        return amount * percent / 100
    }

    fun calculateTotal(amount: Double, tip: Double): Double {
        return amount + tip
    }
}
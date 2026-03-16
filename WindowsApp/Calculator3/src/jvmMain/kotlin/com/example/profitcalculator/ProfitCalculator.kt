package com.example.profitcalculator

import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sqrt

class ProfitCalculator {

    fun powerDistribution(P: Double, mean: Double, sigma: Double): Double {
        return (1 / (sigma * sqrt(2 * Math.PI))) *
                exp(-((P - mean).pow(2)) / (2 * sigma.pow(2)))
    }

    fun calculateDelta(Pc: Double, sigma: Double): Double {
        val step = 0.001
        val range = Pc * 0.05

        var area = 0.0
        var P = Pc - range

        while (P <= Pc + range) {
            area += powerDistribution(P, Pc, sigma) * step
            P += step
        }

        return area
    }

    fun calculateProfit(Pc: Double, delta: Double, B: Double): Double {

        val Wgood = Pc * 24 * delta
        val Wbad = Pc * 24 * (1 - delta)

        return (Wgood - Wbad) * B
    }
}
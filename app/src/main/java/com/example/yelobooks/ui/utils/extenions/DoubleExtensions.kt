package com.example.yelobooks.ui.utils.extenions

/**
 * Created by Youssef El Otmany on 28/06/2026.
 */

/**
 * This method reduces the noice from user evaluation to stars.
 * We only have three cases of stars: entire, half, and empty
 */
fun Double.roundedStars(): Double {

    val decimals: Double = (this % 1).roundTo(2)

    if (decimals == 0.0) return this

    val resultInt = this.toInt()
    val resultDecimal = when {
        decimals < 0.2 ->  0.0
        decimals >= 0.8 ->  1.0
        else -> 0.5
    }

    return resultInt.toDouble() + resultDecimal
}

fun Double.roundTo(decimals: Int): Double {

    return "%.${decimals}f".format(this).toDouble()
}

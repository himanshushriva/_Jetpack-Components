package com.example.databindingcalculator.using_observable

import androidx.databinding.InverseMethod

object Converters {

    /*@JvmStatic
    fun intToString(value: Int): String {
        return value.toString()
    }

    @JvmStatic
    @InverseMethod("intToString")
    fun stringToInt(value: String): Int {
        return value.toIntOrNull() ?: 0
    }*/

    @JvmStatic
    fun stringToInt(value: String): Int {
        return value.toIntOrNull() ?: 0
    }

    @JvmStatic
    @InverseMethod("stringToInt")
    fun intToString(value: Int): String {
        return value.toString()
    }
}

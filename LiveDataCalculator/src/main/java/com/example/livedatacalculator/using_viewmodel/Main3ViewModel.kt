package com.example.livedatacalculator.using_viewmodel

import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class Main3ViewModel : ViewModel() {

    val number1 = MutableLiveData<String>()
    val number2 = MutableLiveData<String>()

    val total = MediatorLiveData<Int>().apply {
        fun calculate() {
            val n1 = number1.value?.toIntOrNull() ?: 0
            val n2 = number2.value?.toIntOrNull() ?: 0
            value = n1 + n2
        }

        addSource(number1) { calculate() }
        addSource(number2) { calculate() }
    }
}

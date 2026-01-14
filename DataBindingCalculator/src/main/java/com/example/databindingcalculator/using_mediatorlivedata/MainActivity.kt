package com.example.databindingcalculator.using_mediatorlivedata

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import com.example.databindingcalculator.R
import com.example.databindingcalculator.databinding.ActivityMain2Binding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMain2Binding

    var num1 = MutableLiveData("")
    var num2 = MutableLiveData("")

    //Here it works without initializing it immediately (but it is not recommended)
    lateinit var sum: MediatorLiveData<String>      ////without extension function version


    //LiveData should be initialized immediately means at the time of declaration
    //Using extension function
    /*val sum = MediatorLiveData<String>().apply {
        addSource(num1) { this.calculate() }
        addSource(num2) { calculate() }
    }*/


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.mainActivity = this
        binding.lifecycleOwner = this


        //without extension function
        sum = MediatorLiveData("").apply {
            addSource(num1) { calculate(this) }
            addSource(num2) { calculate(this) }
        }
    }

    //without extension function
    private fun calculate(mediatorLiveData: MediatorLiveData<String>) {
        val a = num1.value?.toIntOrNull() ?: 0
        val b = num2.value?.toIntOrNull() ?: 0
        mediatorLiveData.value = (a + b).toString()
    }

    //with extension function
    /*private fun MediatorLiveData<String>.calculate() {
        val a = num1.value?.toIntOrNull() ?: 0
        val b = num2.value?.toIntOrNull() ?: 0
        value = (a + b).toString()
    }*/
}
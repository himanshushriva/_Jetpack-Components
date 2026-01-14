package com.example.databindingcalculator.using_observable

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.databinding.ObservableField
import androidx.databinding.ObservableInt
import com.example.databindingcalculator.R
import com.example.databindingcalculator.databinding.ActivityMain3Binding

//This version requires Binding Adapter
class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMain3Binding

    val num1 = ObservableField("0")
    val num2 = ObservableField("0")
    var sum = ObservableInt(0)

    //lateinit var sum = ObservableInt(0)
    //val number = ObservableField<Int>(0)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main3)

        binding.mainActivity = this


        /*num1.addOnPropertyChangedCallback(object : Observable.OnPropertyChangedCallback() {
            override fun onPropertyChanged(
                sender: Observable?,
                propertyId: Int
            ) {
                calculateSum()
            }
        })
        num2.addOnPropertyChangedCallback(object : Observable.OnPropertyChangedCallback() {
            override fun onPropertyChanged(
                sender: Observable?,
                propertyId: Int
            ) {
                calculateSum()
            }
        })*/


        // Automatically recalculate sum when inputs change
        num1.addOnPropertyChangedCallback(callback)
        num2.addOnPropertyChangedCallback(callback)
    }

    private val callback = object : androidx.databinding.Observable.OnPropertyChangedCallback() {
        override fun onPropertyChanged(sender: androidx.databinding.Observable?, propertyId: Int) {
            //sum.set(num1.get() + num2.get())
            val a = num1.get()?.toInt() ?: 0
            val b = num2.get()?.toInt() ?: 0
            sum.set(a + b)
        }
    }

    /*fun calculateSum() {
        val value = num1.get() + num2.get()
        sum.set(value)

        //sum.value = (num1.value?.toIntOrNull() ?: 0)
        //            .plus(num2.value?.toIntOrNull() ?: 0)
        //            .toString()
    }*/
}
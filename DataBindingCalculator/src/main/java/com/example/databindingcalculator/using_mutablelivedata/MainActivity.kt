package com.example.databindingcalculator.using_mutablelivedata

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.MutableLiveData
import com.example.databindingcalculator.R
import com.example.databindingcalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val TAG: String = "MainActivity"
    lateinit var binding: ActivityMainBinding

    val num1 = MutableLiveData("")
    val num2 = MutableLiveData("")
    val sum : MutableLiveData<String> = MutableLiveData("0")
    //val sum = MutableLiveData<String>()
    //lateinit var sum : MutableLiveData<String>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        binding.mainActivity = this@MainActivity
        binding.lifecycleOwner = this

        num1.observe(this) { calculateSum() }
        num2.observe(this) { calculateSum() }


        //We observe those LiveData/MutableLiveData whose value is going to change, not them(sum) whose value we are going to change by observing those previous LiveData (num1 and num2).
        //This is a blocking code (main thread is blocked). Because here we are observing sum and also updating its value inside the observer which calls the observer again and it leads to a loop of calling the observer again and again, and so the main thread gets blocked.
        /*sum.observe(this) {
            //sum.value = num1.value + num2.value
            Log.d(TAG, "observe: val i = 0 ; i++")
            sum.value = num1.value?.toIntOrNull()?.plus(num2.value?.toIntOrNull() ?: 0).toString()

            //val tempSum = num1.value?.toIntOrNull()?.plus(num2.value?.toIntOrNull() ?: 0)
            //sum.value = tempSum.toString() //MutableLiveData(tempSum.toString())
            //sum = MutableLiveData("$tempSum")
        }*/



        //calculateSum()        //calling calculateSum() of @InverseMethod
    }


    private fun calculateSum() {
        val a = num1.value?.toIntOrNull() ?: 0
        val b = num2.value?.toIntOrNull() ?: 0
        sum.value = (a + b).toString()

        //sum.value = (num1.value?.toIntOrNull() ?: 0)
        //            .plus(num2.value?.toIntOrNull() ?: 0)
        //            .toString()
    }



    //Experiment
    /*@InverseMethod("calculateSum")
    fun calculateSum() {
        //binding.tvSum.text = sum.toString()
    }


    //@JvmStatic
    fun intToString(value: Int): String {
        return value.toString()
    }

    //@JvmStatic
    @InverseMethod("intToString")
    fun stringToInt(value: String): Int {
        return value.toIntOrNull() ?: 0
    }*/


    //call this function from layout file and pass a and b from there as well
    /*fun add(a: String?, b: String?): String {
        val x = a?.toIntOrNull() ?: 0
        val y = b?.toIntOrNull() ?: 0
        return (x + y).toString()
    }*/

    //this won't be called from layout file
    //because, android:text="@{mainActivity.add(mainActivity.num1, mainActivity.num2)}"  has num1 and num2 inside it so it will observe them to call the observer
    //but, android:text="@{mainActivity.add()}" does not have any LiveData object to observe so it only calls the below add() method once.
    /*fun add(): String {
        val x = num1.value?.toIntOrNull() ?: 0
        val y = num2.value?.toIntOrNull() ?: 0
        return (x + y).toString()
    }*/

}
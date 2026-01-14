package com.example.livedatacalculator.using_mediatorlivedata

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import com.example.livedatacalculator.R

//This activity shows real time addition of two numbers. If I change the text of any of the two EditTexts, the TextView will be changed automatically. (Because addTextChangedListener is applied on Both the EditTexts.)
//Using MediatorLiveData which is a LiveData subclass which may observe other LiveData/MutableLiveData objects and react on OnChanged events from them.
class MainActivity2 : AppCompatActivity() {

    private val number1 = MutableLiveData<String>()
    private val number2 = MutableLiveData<String>()
    private val total = MediatorLiveData<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val et1 = findViewById<EditText>(R.id.editText1)
        val et2 = findViewById<EditText>(R.id.editText2)
        val tvTotal = findViewById<TextView>(R.id.textViewTotal)

        total.addSource(number1) { calculate() }
        total.addSource(number2) { calculate() }

        et1.addTextChangedListener {
            number1.value = it.toString()
        }

        et2.addTextChangedListener {
            number2.value = it.toString()
        }

        total.observe(this) { sum ->
            tvTotal.text = sum.toString()
        }
    }

    private fun calculate() {
        val n1 = number1.value?.toIntOrNull() ?: 0
        val n2 = number2.value?.toIntOrNull() ?: 0
        total.value = n1 + n2
    }
}
package com.example.livedatacalculator.using_viewmodel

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
import androidx.lifecycle.ViewModelProvider
import com.example.livedatacalculator.R

class MainActivity3 : AppCompatActivity() {

    private lateinit var viewModel: Main3ViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        viewModel = ViewModelProvider(this)[Main3ViewModel::class.java]

        val et1 = findViewById<EditText>(R.id.editText1)
        val et2 = findViewById<EditText>(R.id.editText2)
        val tvTotal = findViewById<TextView>(R.id.textViewTotal)

        et1.addTextChangedListener {
            viewModel.number1.value = it.toString()
        }

        et2.addTextChangedListener {
            viewModel.number2.value = it.toString()
        }

        viewModel.total.observe(this) { sum ->
            tvTotal.text = sum.toString()
        }
    }
}

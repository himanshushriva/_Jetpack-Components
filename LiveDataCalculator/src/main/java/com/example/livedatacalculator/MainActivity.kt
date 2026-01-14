package com.example.livedatacalculator

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.MutableLiveData

class MainActivity : AppCompatActivity() {

    private val TAG: String = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvSum = findViewById<TextView>(R.id.tvSum)
        val et1 = findViewById<EditText>(R.id.editText1)
        val et2 = findViewById<EditText>(R.id.editText2)


//        val editText1LiveData = MutableLiveData(et1.text)
//        val editText2LiveData = MutableLiveData(et2.text)

        val sumLiveData = MutableLiveData<Int>()

        et2.addTextChangedListener {
            Log.d(TAG, "onCreate: 2")
            //sumLiveData.value = editText1.text as Int + editText2.text as Int
            sumLiveData.value = (et1.text.toString().toIntOrNull() ?: 0) + (et2.text.toString().toIntOrNull() ?: 0)
        }

        sumLiveData.observe(this@MainActivity, {
            tvSum.text = it.toString()          //it == sumLiveData.value
        })
    }
}
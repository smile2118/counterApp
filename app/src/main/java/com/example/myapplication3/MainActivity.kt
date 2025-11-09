package com.example.myapplication3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var count = 0
    private lateinit var textCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textCount = findViewById<TextView>(R.id.textViewCount)
        val buttonIncrement = findViewById<Button>(R.id.buttonIncrement)
        val buttonReset = findViewById<Button>(R.id.buttonReset)

        buttonIncrement.setOnClickListener {
            count++
            updateCountDisplay()
        }

        buttonReset.setOnClickListener {
            count = 0
            updateCountDisplay()
        }
    }

    private fun updateCountDisplay() {
        textCount.text = getString(R.string.count, count)
    }
}
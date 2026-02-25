package com.example.temp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTemperature = findViewById<EditText>(R.id.etTemperature)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnConvert.setOnClickListener {

            val tempStr = etTemperature.text.toString()

            if (tempStr.isEmpty()) {
                Toast.makeText(this, "Enter temperature", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val celsius = tempStr.toDouble()
            val fahrenheit = (celsius * 9/5) + 32

            tvResult.text = "Fahrenheit: %.2f".format(fahrenheit)
        }
    }
}
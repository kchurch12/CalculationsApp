package com.example.calculationsapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find the views
        val num1 = findViewById<EditText>(R.id.editNum1)
        val num2 = findViewById<EditText>(R.id.editNum2)
        val group = findViewById<RadioGroup>(R.id.opGroup)
        val btn = findViewById<Button>(R.id.btnCalc)
        val resultText = findViewById<TextView>(R.id.tvResult)

        btn.setOnClickListener {
            // Get values and convert to Integers (using 0 as fallback)
            val firstVal = num1.text.toString().toIntOrNull() ?: 0
            val secondVal = num2.text.toString().toIntOrNull() ?: 0

            // Check which radio button is selected
            val result = when (group.checkedRadioButtonId) {
                R.id.rbAdd -> firstVal + secondVal
                R.id.rbSub -> firstVal - secondVal
                R.id.rbMul -> firstVal * secondVal
                else -> firstVal + secondVal
            }

            // Display the result
            resultText.text = "Result: $result"
        }
    }
}
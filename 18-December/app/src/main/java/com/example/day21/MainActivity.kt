package com.example.day21

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var etNumber1: EditText
    lateinit var etNumber2: EditText
    lateinit var tvResult: TextView
    lateinit var btnAdd: Button
    lateinit var btnSub: Button
    lateinit var btnMultiply: Button
    lateinit var btnDivision: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etNumber1 = findViewById(R.id.firstNumber)
        etNumber2 = findViewById(R.id.secondNumber)

        tvResult = findViewById<TextView>(R.id.result)
        btnAdd = findViewById<Button>(R.id.btnAdd)
        btnSub = findViewById(R.id.btnSub)
        btnMultiply = findViewById(R.id.btnMult)
        btnDivision = findViewById(R.id.btnDiv)

        btnAdd.setOnClickListener {
            val a = etNumber1.text.toString().toInt()
            val b = etNumber2.text.toString().toInt()
            val result = a + b
            tvResult.text = "Addition of $a and $b is $result"
        }

        btnSub.setOnClickListener {
            val a = etNumber1.text.toString().toInt()
            val b = etNumber2.text.toString().toInt()

            val result = a - b
            tvResult.text = "Subtraction of $a and $b is $result"
        }

        btnMultiply.setOnClickListener {
            val a = etNumber1.text.toString().toInt()
            val b = etNumber2.text.toString().toInt()

            val result = a * b
            tvResult.text = "Multiplication of $a and $b is $result"
        }

        btnDivision.setOnClickListener {
            val a = etNumber1.text.toString().toFloat()
            val b = etNumber2.text.toString().toFloat()

            val result = a / b
            tvResult.text = "Division of $a and $b is $result"
        }

    }
}
package com.example.day21

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.day21.R.id.main
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    lateinit var red : Button
    lateinit var yellow : Button
    lateinit var green : Button
    lateinit var blue : Button
    lateinit var result : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        red = findViewById<Button>(R.id.btnRed)
        yellow = findViewById<Button>(R.id.btnYellow)
        green = findViewById<Button>(R.id.btnGreen)
        blue = findViewById<Button>(R.id.btnBlue)
        result = findViewById<TextView>(R.id.result)

        red.setOnClickListener {
            result.text = "The selected color is red"
        }

        yellow.setOnClickListener {
            result.text = "The selected color is yellow"
        }

        green.setOnClickListener {
            result.text = "The selected color is green"
        }

        blue.setOnClickListener {
            result.text = "The selected color is blue"
        }

    }
}
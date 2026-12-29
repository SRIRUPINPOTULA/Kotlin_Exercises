package com.example.intentassignmentsetresult

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentassignmentsetresult.databinding.ActivityMain2Binding
import com.example.intentassignmentsetresult.databinding.ActivityMainBinding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMain2Binding
    private fun sendResult(succeeded: Boolean) {
        val resultIntent = Intent()
        resultIntent.putExtra("succeeded", succeeded)
        setResult(RESULT_OK, resultIntent)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.tvAmount.text = intent.getStringExtra("amount")

        binding.onSuccess.setOnClickListener {
            sendResult(true)
        }

        binding.onFailure.setOnClickListener {
            sendResult(false)
        }
    }
}
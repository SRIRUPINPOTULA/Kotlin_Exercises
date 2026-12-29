package com.example.intentassignmentsetresult

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentassignmentsetresult.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
            result ->
            if (result.resultCode != RESULT_OK) {
                binding.centralMessage.text = "Cancelled"
            } else if (result.data?.getBooleanExtra("succeeded", false) == true) {
                binding.centralMessage.text = "Success"
            } else {
                binding.centralMessage.text = "Failed"
            }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btn1.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("amount", "$25")
            resultLauncher.launch(intent)
        }
        binding.btn2.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("amount", "$35")
            resultLauncher.launch(intent)
        }
        binding.btn3.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("amount", "$45")
            resultLauncher.launch(intent)
        }
        binding.btn4.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("amount", "$55")
            resultLauncher.launch(intent)
        }


    }
}
package com.example.listgrid

import android.R
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.listgrid.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMain2Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding  = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val countries = listOf(
            "India", "United States", "United Kingdom", "Canada", "Australia",
            "Germany", "France", "Japan", "South Korea", "Brazil",
            "Mexico", "Italy", "Spain", "Netherlands", "Sweden",
            "Switzerland", "Singapore", "South Africa", "New Zealand", "Argentina"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, countries)
        binding.gridItems.adapter = adapter
    }
}
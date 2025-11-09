package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityStartingBinding

/**
 * Starting Screen (Empty Cart state).
 * Navigates to the ProductActivity on "Start Shopping" click.
 */
class StartingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStartingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStartingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Starting Screen -> Product Screen (Forward Navigation)
        binding.btnStartShopping.setOnClickListener {
            val intent = Intent(this, ProductActivity::class.java)
            startActivity(intent)
        }
    }
}
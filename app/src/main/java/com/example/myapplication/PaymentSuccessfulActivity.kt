package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityPaymentSuccessfulBinding

/**
 * Payment Successful Screen.
 * Contains the final action button ("DONE") to navigate back to the main StartingActivity.
 */
class PaymentSuccessfulActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentSuccessfulBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentSuccessfulBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initListeners()
    }

    private fun initListeners() {
        // DONE Button: Navigates back to the first screen (StartingActivity)
        binding.btnDone.setOnClickListener {
            val intent = Intent(this, StartingActivity::class.java).apply {
                // Clear all intermediate activities (Product, MyCart, PaymentSuccessful) from the stack
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
            // finish() is optional here as FLAG_ACTIVITY_CLEAR_TOP clears this activity, but harmless.
        }
    }
}
package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example. myapplication.databinding.ActivityProductBinding

/**
 * Product Screen.
 * Passes the product price to MyCartActivity on "Add To Cart" click.
 */
class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding
    // The fixed product price as specified in the instructions (e.g., $120)
    private val productPrice = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Navigation and Data: Product Screen -> My Cart Screen
        // Uses the ID: btn_add_to_cart inside the linear layout ll_bottom_actions
        binding.btnAddToCartUnique.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java).apply {
                // Pass the product price (120) using the defined constant key
                putExtra(Constants.EXTRA_PRODUCT_PRICE, productPrice)
            }
            startActivity(intent)
        }
    }
}
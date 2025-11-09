package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import com.example.myapplication.databinding.ActivityMyCartBinding



/**
 * My Cart Screen.
 * Handles data retrieval, quantity change logic, and total price calculation.
 */
class MyCartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyCartBinding

    // Product price received from the Intent
    private var productPrice: Int = 0

    // Current quantity state, initialized to 2 to match the design example
    private var currentQuantity: Int = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Data Retrieval: Get the product price passed from ProductActivity
        productPrice = intent.getIntExtra(Constants.EXTRA_PRODUCT_PRICE, 0)

        // 2. Setup
        initUI()
        setupListeners()
        updateTotal()
    }

    private fun initUI() {
        // Accessing view inside card_cart_item
        binding.tvCartProductPrice.text = "${productPrice}$"

        // Accessing view inside card_cart_item
        binding.tvQuantity.text = currentQuantity.toString()
    }

    private fun setupListeners() {
        // Back Navigation: Accessing view inside ll_top_bar
        binding.ivBackArrow.setOnClickListener {
            finish() // Goes back to the previous activity (ProductActivity)
        }

        // Place Order: Accessing view inside cl_bottom_summary
        binding.btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, PaymentSuccessfulActivity::class.java)
            startActivity(intent)
        }

        // Quantity Control '+': Accessing view inside card_cart_item
        binding.btnIncrementQuantity.setOnClickListener {
            currentQuantity++
            updateTotal()
        }

        // Quantity Control '-': Accessing view inside card_cart_item
        binding.btnDecrementQuantity.setOnClickListener {
            // Rule: Quantity must not drop below 1.
            if (currentQuantity > 1) {
                currentQuantity--
                updateTotal()
            }
        }
    }

    /**
     * Recalculates the total price based on current quantity and product price,
     * and updates the relevant TextViews (Subtotal and Total).
     */
    private fun updateTotal() {
        val newTotal = currentQuantity * productPrice
        val totalText = "$newTotal $"

        // 1. Update quantity display (inside card_cart_item)
        binding.tvQuantity.text = currentQuantity.toString()

        // 2. Update Subtotal label (inside cl_bottom_summary)
        binding.tvSubtotalLabel.text = "Subtotal (${currentQuantity} items)"

        // 3. Update Total price display (inside cl_bottom_summary)
        binding.tvTotalPrice.text = totalText
    }
}

private fun Any.setOnClickListener(function: () -> Unit) {

}

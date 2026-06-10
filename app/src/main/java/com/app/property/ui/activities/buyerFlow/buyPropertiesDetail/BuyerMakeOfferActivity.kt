package com.app.property.ui.activities.buyerFlow.buyPropertiesDetail

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityBuyerMakeOfferBinding

class BuyerMakeOfferActivity : AppCompatActivity() {

    // 1. Declare the binding variable
    private lateinit var binding: ActivityBuyerMakeOfferBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 2. Initialize the binding
        binding = ActivityBuyerMakeOfferBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setClicks()
    }

    private fun setClicks() {
        binding.apply {
            backIV.setOnClickListener {
                finish()
            }
            saveTV.setOnClickListener {
                finish()
            }
        }
    }
}

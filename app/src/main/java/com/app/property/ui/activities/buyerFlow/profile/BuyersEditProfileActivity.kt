package com.app.property.ui.activities.buyerFlow.profile

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityBuyersEditProfileBinding

class BuyersEditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuyersEditProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityBuyersEditProfileBinding.inflate(layoutInflater)

        setContentView(binding.root)
        setClicks()
    }
    private fun setClicks(){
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
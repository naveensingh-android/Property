package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.property.R
import com.app.property.databinding.ActivityPropertyAddressBinding

class PropertyAddressActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityPropertyAddressBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
    }

    private fun setupClicks() =with(binding) {

        backIV.setOnClickListener {
            finish()
        }
    }
}
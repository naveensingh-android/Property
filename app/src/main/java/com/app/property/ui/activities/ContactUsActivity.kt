package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityContactUsBinding

class ContactUsActivity : AppCompatActivity() {

    private val binding: ActivityContactUsBinding by lazy {
        ActivityContactUsBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
    }

    private fun setupClicks() =with(binding){
        backIV.setOnClickListener {
            finish()
        }
        submitTV.setOnClickListener {
            finish()
        }

    }
}
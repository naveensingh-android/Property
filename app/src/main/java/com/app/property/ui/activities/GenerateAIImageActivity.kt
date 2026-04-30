package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityGenerateAiimageBinding
import com.app.property.utils.setSafeOnClickListener

class GenerateAIImageActivity : AppCompatActivity() {

    private val binding: ActivityGenerateAiimageBinding by lazy {
        ActivityGenerateAiimageBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
    }

    private fun setupClicks() =with(binding) {

        backIV.setSafeOnClickListener {
            finish()
        }
        useTV.setSafeOnClickListener {
            finish()
        }
    }
}
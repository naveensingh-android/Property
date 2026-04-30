package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityTourRequestsBinding

class TourRequestsActivity : AppCompatActivity() {

    private val binding: ActivityTourRequestsBinding by lazy {
        ActivityTourRequestsBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupClicks()
    }

    private fun setupClicks() = with(binding) {

    }
}
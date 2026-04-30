package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityComparePropertyImageBinding

class ComparePropertyImageActivity : AppCompatActivity() {

    private val binding: ActivityComparePropertyImageBinding by lazy {
        ActivityComparePropertyImageBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        initViews()
        setupClicks()
    }

    private fun initViews() = with(binding) {


    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }
    }
}
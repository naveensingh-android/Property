package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.ui.activities.SearchActivity
import com.app.property.databinding.ActivitySelectYourLocationBinding
import com.app.property.utils.setSafeOnClickListener

class SelectYourLocationActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivitySelectYourLocationBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupClicks()
    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }
        useLocationContainer.setSafeOnClickListener {
            val intent = Intent(this@SelectYourLocationActivity, SearchActivity::class.java)
            startActivity(intent)
        }

    }
}
package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivitySearchBinding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.setSafeOnClickListener

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()

        setupClicks()
    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }
        confirmLocationTV.setSafeOnClickListener {

            val intent = Intent(this@SearchActivity, AgentFlowBottomNavActivity::class.java).apply {
                startActivity(intent)
            }

            startActivity(intent)
            finish()
        }
    }
}
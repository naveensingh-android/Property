package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.AllPropertyTourRequestsAdapter
import com.app.property.databinding.ActivityAllPropertyTourRequestBinding

class AllPropertyTourRequestActivity : AppCompatActivity() {

    private val binding: ActivityAllPropertyTourRequestBinding by lazy {
        ActivityAllPropertyTourRequestBinding.inflate(layoutInflater)
    }

    // Pass the navigation logic here
    private val tourRequestsAdapter by lazy {
        AllPropertyTourRequestsAdapter {
            val intent = Intent(this, PendingTourRequestsActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupUI()
        setupClicks()
    }

    private fun setupUI() = with(binding) {
        allPropertyTourRequestsRV.apply {
            layoutManager = LinearLayoutManager(this@AllPropertyTourRequestActivity)
            adapter = tourRequestsAdapter
        }
        tourRequestsAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
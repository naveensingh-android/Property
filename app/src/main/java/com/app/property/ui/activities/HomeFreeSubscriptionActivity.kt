package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.ComingSoonPropertyAdapter
import com.app.property.adapter.agentFlowAdapter.ListedPropertiedAdapter
import com.app.property.adapter.agentFlowAdapter.PropertyAdapter
import com.app.property.databinding.ActivityHomeFreeSubscriptionBinding

class HomeFreeSubscriptionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeFreeSubscriptionBinding

    // Adapters
    private lateinit var listedPropertyAdapter: ListedPropertiedAdapter
    private lateinit var comingSoonAdapter: ComingSoonPropertyAdapter
    private lateinit var propertyAdapter: PropertyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeFreeSubscriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListedPropertiesRV()
        setupComingSoonRV()
        setupPropertyRV()
        setupClicks()
    }

    private fun setupListedPropertiesRV() {
        listedPropertyAdapter = ListedPropertiedAdapter()
        binding.listedPropertiedRV.apply {
            layoutManager = LinearLayoutManager(
                this@HomeFreeSubscriptionActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = listedPropertyAdapter
            clipToPadding = false
            clipChildren = false
        }
        listedPropertyAdapter.submitList(listOf(1, 2, 3, 4, 5, 6))
    }

    private fun setupComingSoonRV() {
        comingSoonAdapter = ComingSoonPropertyAdapter {

            val intent = Intent(this@HomeFreeSubscriptionActivity, ChatActivity::class.java)
            startActivity(intent)
        }
        binding.comingSoonPropertyRV.apply {
            layoutManager = LinearLayoutManager(
                this@HomeFreeSubscriptionActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = comingSoonAdapter
            clipToPadding = false
            clipChildren = false
        }
        comingSoonAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupPropertyRV() {
        propertyAdapter = PropertyAdapter()
        binding.propertyRV.apply {
            layoutManager = LinearLayoutManager(
                this@HomeFreeSubscriptionActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = propertyAdapter

            clipToPadding = false
            clipChildren = false
        }

        propertyAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {

    }
}
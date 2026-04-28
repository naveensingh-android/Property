package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.adapter.agentFlowAdapter.NearbyBuyersAdapter
import com.app.property.databinding.ActivityNearbyBuyersBinding
import com.app.property.ui.activities.vendorFlow.VendorsProfileActivity

class NearbyBuyersActivity : AppCompatActivity() {

    private val binding: ActivityNearbyBuyersBinding by lazy {
        ActivityNearbyBuyersBinding.inflate(layoutInflater)
    }
    private val nearbyAdapter by lazy {
        NearbyBuyersAdapter { clickedItem ->
            val intent = Intent(this, VendorsProfileActivity::class.java)
            intent.putExtra("name", clickedItem)
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        initAdapter()
    }

    private fun initAdapter() {
        binding.nearbyBuyersRV.apply {
            layoutManager = GridLayoutManager(this@NearbyBuyersActivity, 2)
            adapter = nearbyAdapter
        }

        // Dummy data
        nearbyAdapter.submitList(
            listOf("Agent 1", "Agent 2", "Agent 3", "Agent 4")
        )
    }
}
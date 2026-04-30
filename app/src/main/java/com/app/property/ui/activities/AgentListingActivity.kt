package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.adapter.agentFlowAdapter.AgentListingAdapter
import com.app.property.databinding.ActivityAgentListingBinding
import com.app.property.ui.fragment.bottomTabs.ChatFragment

class AgentListingActivity : AppCompatActivity() {

    private val binding by lazy { ActivityAgentListingBinding.inflate(layoutInflater) }
    private lateinit var agentAdapter: AgentListingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupAdapter()
        setupClicks()
    }

    private fun setupAdapter() {
        agentAdapter = AgentListingAdapter { position ->
            val intent = Intent(this@AgentListingActivity, ChatActivity::class.java)
            startActivity(intent)
        }

        binding.agentListingRV.apply {
            layoutManager = GridLayoutManager(this@AgentListingActivity, 2)
            adapter = agentAdapter
        }

        agentAdapter.submitList(listOf("", "", "", ""))
    }

    private fun setupClicks() =with(binding){
        backIV.setOnClickListener {
            finish()
        }
    }
}
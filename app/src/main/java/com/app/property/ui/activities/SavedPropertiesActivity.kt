package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.SavePropertyAdapter
import com.app.property.databinding.ActivitySavedPropertiesBinding

class SavedPropertiesActivity : AppCompatActivity() {

    private val binding: ActivitySavedPropertiesBinding by lazy {
        ActivitySavedPropertiesBinding.inflate(layoutInflater)
    }

    private val savePropertyAdapter by lazy {
        SavePropertyAdapter { propertyId ->
            val intent = Intent(this, OthersAgentViewDetailActivity::class.java).apply {
            }
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecycler()
        setupClicks()

        val dummyList = listOf(1, 2, 3, 4)
        savePropertyAdapter.submitList(dummyList)
    }

    private fun setupRecycler() = with(binding) {
        savedPropertiesRV.layoutManager = LinearLayoutManager(this@SavedPropertiesActivity)
        savedPropertiesRV.adapter = savePropertyAdapter
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
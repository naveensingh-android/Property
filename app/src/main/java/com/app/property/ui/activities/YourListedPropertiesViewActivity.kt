package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.YourListedPropertyAdapter
import com.app.property.databinding.ActivityYourListedPropertiesViewBinding

class YourListedPropertiesViewActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityYourListedPropertiesViewBinding.inflate(layoutInflater)
    }

    private val propertyAdapter by lazy {
        YourListedPropertyAdapter { clickedItem ->

            val intent = Intent(this, YourListedPropertiesDetailActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() = with(binding) {
        urListedPropertyRV.layoutManager =
            LinearLayoutManager(this@YourListedPropertiesViewActivity)
        urListedPropertyRV.adapter = propertyAdapter
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
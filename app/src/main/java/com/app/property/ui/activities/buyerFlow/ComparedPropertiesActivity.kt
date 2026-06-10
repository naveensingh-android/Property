package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.buyerFlowAdapter.ComparePropertiesAdapter
import com.app.property.databinding.ActivityComparedPropertiesBinding

class ComparedPropertiesActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityComparedPropertiesBinding.inflate(layoutInflater)
    }

    private lateinit var comparePropertiesAdapter: ComparePropertiesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        comparePropertiesAdapter = ComparePropertiesAdapter { position ->
            // Handle click
        }

        binding.comparePropertiesRV.apply {
            layoutManager = LinearLayoutManager(this@ComparedPropertiesActivity)
            adapter = comparePropertiesAdapter
        }

        // Change (0..3) to (0..9) to show 10 items
        comparePropertiesAdapter.submitList((0..9).toList())
    }
}
package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.buyerFlowAdapter.MyPropertiesAdapter
import com.app.property.databinding.ActivityMyPropertiesBinding

class MyPropertiesActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityMyPropertiesBinding.inflate(layoutInflater)
    }

    private val propertiesAdapter by lazy {
        MyPropertiesAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() = with(binding) {
        myPropertyRV.apply {
            layoutManager = LinearLayoutManager(this@MyPropertiesActivity)
            adapter = propertiesAdapter
        }

        propertiesAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
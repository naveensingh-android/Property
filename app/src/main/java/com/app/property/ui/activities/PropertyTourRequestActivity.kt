package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.PropertyTourRequestAdapter
import com.app.property.databinding.ActivityPropertyTourRequestBinding

class PropertyTourRequestActivity : AppCompatActivity() {

    private val binding: ActivityPropertyTourRequestBinding by lazy {
        ActivityPropertyTourRequestBinding.inflate(layoutInflater)
    }

    private val tourAdapter by lazy { PropertyTourRequestAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() = with(binding.propertyTourRequestRV) {
        layoutManager = LinearLayoutManager(this@PropertyTourRequestActivity)
        adapter = tourAdapter
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
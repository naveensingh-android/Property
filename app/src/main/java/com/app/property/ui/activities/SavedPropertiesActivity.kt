package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.SavePropertyAdapter
import com.app.property.databinding.ActivitySavedPropertiesBinding
import kotlin.getValue

class SavedPropertiesActivity : AppCompatActivity() {

    private val binding: ActivitySavedPropertiesBinding by lazy {
        ActivitySavedPropertiesBinding.inflate(layoutInflater)
    }

    private val savePropertyAdapter by lazy {
        SavePropertyAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecycler()
        setupClicks()
    }

    private fun setupRecycler() = with(binding) {
        savedPropertiesRV.layoutManager =
            LinearLayoutManager(this@SavedPropertiesActivity)
        savedPropertiesRV.adapter = savePropertyAdapter
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

    }
}
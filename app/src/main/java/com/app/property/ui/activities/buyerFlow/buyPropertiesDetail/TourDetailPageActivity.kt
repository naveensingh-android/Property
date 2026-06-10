package com.app.property.ui.activities.buyerFlow.buyPropertiesDetail

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.adapter.agentFlowAdapter.PropertyDetailsAdapter
import com.app.property.databinding.ActivityTourDetailPageBinding

class TourDetailPageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTourDetailPageBinding
    private val detailsAdapter by lazy { PropertyDetailsAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTourDetailPageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        setUpRecyclerViewUI()
        setClicks()
    }
    private fun setClicks() {
        binding.apply {
            backIV.setOnClickListener {
                finish()
            }

            cancelTV.setOnClickListener {
                finish()

            }
        }
    }

    private fun setUpRecyclerViewUI() = with(binding) {
        propertyDetailsRV.adapter = detailsAdapter

        val propertyInfo = listOf(
            Pair("Name:", "Active"),
            Pair("Email:", "$6,566 / Year"),
            Pair("Date:", "$120 / Month"),
            Pair("Time:", "2020")
        )

        detailsAdapter.submitList(propertyInfo)
    }
}
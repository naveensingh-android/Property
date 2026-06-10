package com.app.property.ui.activities.buyerFlow.quotationReceived

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.PropertyDetailsAdapter
import com.app.property.databinding.ActivityBuyerAddedPropertyBinding

class BuyerAddedPropertyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuyerAddedPropertyBinding
    private val detailsAdapter by lazy { PropertyDetailsAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityBuyerAddedPropertyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setUpRecyclerViewUI()

    }
    private fun setUpRecyclerViewUI() = with(binding) {
        propertyDetailsRV.adapter = detailsAdapter

        val propertyInfo = listOf(
            Pair("Status:", "Active"),
            Pair("Taxes", "$6,566 / Year"),
            Pair("HOA Fees", "$120 / Month"),
            Pair("Year Built", "2020"),
            Pair("County", "San Fernando Valley"),
            Pair("Property Type:", "Condo"),
            Pair("DOM:", "45 Days"),
            Pair("Property Size:", "3200 sq. ft"),
            Pair("Bedrooms:", "4 + Maid"),
            Pair("Bathrooms:", "4")
        )

        detailsAdapter.submitList(propertyInfo)
    }
}
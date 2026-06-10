package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge 
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.PropertyDetailTrendingAdapter
import com.app.property.dataModel.PropertyImage1
import com.app.property.dataModel.PropertyTrendingListing
import com.app.property.databinding.ActivityMarketTrendBinding

class MarketTrendActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMarketTrendBinding
    private val sharedPool = RecyclerView.RecycledViewPool()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMarketTrendBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupMainRecyclerView()
         setClicks()
    }
    private fun setClicks(){
        binding.apply {
            backIV.setOnClickListener {
                finish()
            }
        }
    }
    private fun getDummyPropertyData(): List<PropertyTrendingListing> {
        val images = listOf(
            PropertyImage1(1, R.drawable.ic_luxury_penthouse),
            PropertyImage1(2, R.drawable.ic_luxury_penthouse)
        )
        return listOf(
            PropertyTrendingListing(
                "Jersey City",
                "New Jersey",
                "1,250 Buyers",
                1,
                getString(R.string.sqft_1800),
                getString(R.string.duplex_single_family),
                getString(R.string.staten_island_new_york),
                getString(R.string.price_3995),
                images
            ),
            PropertyTrendingListing(
                "Jersey City",
                "New Jersey",
                "1,250 Buyers",
                2,
                getString(R.string.sqft_2200),
                getString(R.string.penthouse_double_family),
                getString(R.string.manhattan_new_york),
                getString(R.string.price_5250),
                images
            )
        )
    }
    private fun setupMainRecyclerView() {
        val propertyData = getDummyPropertyData()

        binding.trendRV.apply {
            layoutManager = LinearLayoutManager(this@MarketTrendActivity)
            adapter = PropertyDetailTrendingAdapter(propertyData, sharedPool)
            setHasFixedSize(true)
        }
    }
}
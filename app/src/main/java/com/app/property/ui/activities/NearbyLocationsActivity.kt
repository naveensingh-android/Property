package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.LocationDetail
import com.app.property.adapter.agentFlowAdapter.LocationDetailAdapter
import com.app.property.adapter.agentFlowAdapter.LocationTab
import com.app.property.adapter.agentFlowAdapter.LocationTabsAdapter
import com.app.property.databinding.ActivityNearbyLocationsBinding

class NearbyLocationsActivity : AppCompatActivity() {

    private val binding: ActivityNearbyLocationsBinding by lazy {
        ActivityNearbyLocationsBinding.inflate(layoutInflater)
    }

    private lateinit var tabsAdapter: LocationTabsAdapter
    private lateinit var detailAdapter: LocationDetailAdapter

    private var tabsList = mutableListOf<LocationTab>()
    private var selectedPosition = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupAdapters()
        loadInitialData()
        setupClicks()
    }

    private fun setupAdapters() {
        tabsAdapter = LocationTabsAdapter(tabsList) { position ->
            updateTabSelection(position)
        }

        binding.locationTabsRV.apply {
            layoutManager = LinearLayoutManager(
                this@NearbyLocationsActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = tabsAdapter
            itemAnimator = null
        }

        detailAdapter = LocationDetailAdapter()

        binding.locationDateRV.apply {
            layoutManager = LinearLayoutManager(this@NearbyLocationsActivity)
            adapter = detailAdapter
        }
    }

    private fun loadInitialData() {

        // Tabs
        tabsList.clear()
        tabsList.addAll(
            listOf(
                LocationTab(1, "Schools", true),
                LocationTab(2, "Parks"),
                LocationTab(3, "Airports"),
                LocationTab(4, "Bus Stands"),
                LocationTab(5, "Hospitals")
            )
        )

        selectedPosition = 0
        tabsAdapter.notifyDataSetChanged()

        // Dummy Locations
        val dummyLocations = listOf(
            LocationDetail(1, "Binghamton University", "Attraction · Manhattan, New York", "2.14 miles"),
            LocationDetail(2, "Stony Brook University", "Commercial Area · Manhattan, New York", "2.56 miles"),
            LocationDetail(3, "New York Film Academy", "Art School · Manhattan, New York", "3.01 miles"),
            LocationDetail(4, "Hunter College", "Public College · Manhattan, New York", "4.50 miles"),
            LocationDetail(5, "NYU Stern School of Business", "Business School · Manhattan, New York", "7.11 miles"),
            LocationDetail(6, "The Dalton School", "Private School · Manhattan, New York", "10 miles")
        )

        detailAdapter.submitList(dummyLocations)
    }

    private fun updateTabSelection(newPosition: Int) {

        if (newPosition == selectedPosition) return

        val oldPosition = selectedPosition
        selectedPosition = newPosition

        tabsList[oldPosition] = tabsList[oldPosition].copy(isSelected = false)
        tabsList[newPosition] = tabsList[newPosition].copy(isSelected = true)

        tabsAdapter.notifyItemChanged(oldPosition)
        tabsAdapter.notifyItemChanged(newPosition)
    }

    private fun setupClicks() {
        binding.backIV.setOnClickListener { finish() }
    }
}
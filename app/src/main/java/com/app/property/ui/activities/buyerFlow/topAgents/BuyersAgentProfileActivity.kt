package com.app.property.ui.activities.buyerFlow.topAgents

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.BuyerAdapter
import com.app.property.adapter.buyerFlowAdapter.PropertiesTypeAdapter
import com.app.property.adapter.buyerFlowAdapter.PropertyBuyerAdapter
import com.app.property.dataModel.BuyerModel
import com.app.property.dataModel.PropertyModel
import com.app.property.dataModel.PropertyType
import com.app.property.databinding.ActivityBuyersAgentProfileBinding

class BuyersAgentProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuyersAgentProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBuyersAgentProfileBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        setUpAgentListedProperties()
        setupBuyerRecyclerView()
        setupPropertyRecyclerView()
        setClicks()
    }
    private  fun setClicks(){
        binding.apply {
            backIV.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }
    private fun setupPropertyRecyclerView() {
        val data = getPropertyData()

        val adapter = PropertiesTypeAdapter(data)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(
                this@BuyersAgentProfileActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            this.adapter = adapter
        }
    }

    // 3. Logic for data retrieval defined outside
    private fun getPropertyData(): List<PropertyType> {
        return listOf(
            PropertyType("First time buyer", R.drawable.ic_blue_home),
            PropertyType("Luxury Home", R.drawable.ic_blue_home),
            PropertyType("Relocation", R.drawable.ic_blue_home)
        )
    }
    private fun setupBuyerRecyclerView() {
        val buyers = getBuyerData()

        binding.buyersAgentRV.apply {
            layoutManager = LinearLayoutManager(
                this@BuyersAgentProfileActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = BuyerAdapter(buyers)
        }
    }

    private fun getBuyerData(): List<BuyerModel> {
        return listOf(
            BuyerModel(
                1, getString(R.string.jordanss), R.drawable.dummy_profile
            ),
            BuyerModel(2, getString(R.string.isabella), R.drawable.dummy_profile),
            BuyerModel(3, getString(R.string.david), R.drawable.dummy_profile),
            BuyerModel(4, getString(R.string.michael), R.drawable.dummy_profile)
        )
    }
    private fun setUpAgentListedProperties(){
        binding.apply {
            val properties = getSamplePropertyData()

            binding.agentListedRV.apply {
                layoutManager = LinearLayoutManager(
                    this@BuyersAgentProfileActivity,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )
                adapter = PropertyBuyerAdapter(properties)
                setHasFixedSize(true)
            }
        }
    }
    private fun getSamplePropertyData(): List<PropertyModel> {
        return listOf(
            PropertyModel(
                getString(R.string.price_penthouse),
                getString(R.string.title_penthouse),
                getString(R.string.size_penthouse),
                getString(R.string.location_penthouse),
                R.drawable.ic_luxury_penthouse
            ),
            PropertyModel(
                getString(R.string.price_villa),
                getString(R.string.title_villa),
                getString(R.string.size_villa),
                getString(R.string.location_villa),
                R.drawable.ic_luxury_penthouse
            ),
            PropertyModel(
                getString(R.string.price_apartment),
                getString(R.string.title_apartment),
                getString(R.string.size_apartment),
                getString(R.string.location_apartment),
                R.drawable.ic_luxury_penthouse
            )
        )
    }


}
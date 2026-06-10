package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.adapter.agentFlowAdapter.AmenitiesAdapter
import com.app.property.adapter.buyerFlowAdapter.AmenitieAdapter
import com.app.property.dataModel.AmenitiesModel
import com.app.property.databinding.ActivityBuyersFilterFullViewBinding
import com.app.property.utils.expandable
import com.app.property.utils.toggleSwitch

class BuyersFilterFullViewActivity : AppCompatActivity() {


    private lateinit var binding: ActivityBuyersFilterFullViewBinding
    private val amenityList = mutableListOf<AmenitiesModel>()
    private lateinit var adapter: AmenitieAdapter
    private var isSchoolsOn = false
    private var isFloodsOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBuyersFilterFullViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setAmenitiesRecyclerView()
        setClicks()

    }

    private fun setClicks(){
        expandable(
            binding.homePreferenceTV,
            binding.homeprefernceDownIcon,
            binding.homePreferenceCL
        )
        expandable(
            binding.listingStatusTV,
            binding.listingStatusDownIcon,
            binding.listingStatusCL
        )
        expandable(
            binding.homeFactsTV,
            binding.homeFactsDownIcon,
            binding.homeFactsCL
        )
        expandable(
            binding.amenitiesTV,
            binding.amenitiesDownIcon,
            binding.amenitiesCL
        )

        binding.apply {

          schoolsIV.setOnClickListener {
                isSchoolsOn = toggleSwitch(binding.schoolsIV, isSchoolsOn)
            }
            floodsIV.setOnClickListener {
                isFloodsOn = toggleSwitch(binding.floodsIV, isFloodsOn)
            }
        }
    }

    private fun setAmenitiesRecyclerView() {
        binding.apply {
            // Clear the list before adding to prevent duplicates if the function is called multiple times
            amenityList.clear()
            amenityList.addAll(listOf(
                AmenitiesModel(1, "WiFi"),
                AmenitiesModel(2, "Swimming Pool"),
                AmenitiesModel(2, "Swimming Pool"),
                AmenitiesModel(2, "Swimming Pool"),
                AmenitiesModel(2, "Swimming Pool"),

                AmenitiesModel(3, "Gym")
            ))

            adapter = AmenitieAdapter(amenityList) { selectedItem ->
                // Handle selection
            }

            // Set GridLayoutManager with 2 columns
            binding.recyclerView.layoutManager = GridLayoutManager(
                this@BuyersFilterFullViewActivity,
                2
            )
            binding.recyclerView.adapter = adapter
        }
    }
    }

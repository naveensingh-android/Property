package com.app.property.ui.activities.buyerFlow.home

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.StatusAdapter
import com.app.property.adapter.buyerFlowAdapter.CountAdapter
import com.app.property.dataModel.countModel
import com.app.property.dataModel.statusModel
import com.app.property.databinding.ActivityBuyersFilterBinding
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent

class BuyersFilterActivity : AppCompatActivity() {

    private val binding: ActivityBuyersFilterBinding by lazy {
        ActivityBuyersFilterBinding.inflate(layoutInflater)
    }
    private val bedroomList = mutableListOf<countModel>()
    private val constructionList = mutableListOf<statusModel>()
    private val propertyTypeList = mutableListOf<statusModel>()
    private val categoryList = mutableListOf<statusModel>()
    private val listedByList = mutableListOf<statusModel>()
    private val amenitiesList = mutableListOf<statusModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.areaRangeSlider.post {
            binding.areaRangeSlider.valueFrom = 0f
            binding.areaRangeSlider.valueTo = 100f
            binding.areaRangeSlider.setValues(10f, 70f)
        }

        binding.areaRangeSlider.addOnChangeListener { slider, _, _ ->
            val min = slider.values[0]
            val max = slider.values[1]
        }

        binding.rangeSlider.post {
            binding.rangeSlider.valueFrom = 0f
            binding.rangeSlider.valueTo = 100f
            binding.rangeSlider.setValues(10f, 70f)
        }

        binding.rangeSlider.addOnChangeListener { slider, _, _ ->
            val min = slider.values[0]
            val max = slider.values[1]
        }
        setupData()
        setupConstructionRV()
        setupPropertyTypeRV()
        setupCategoryRV()
        setupListedByRV()
        setupAmenitiesRV()
        setupBedroomData()
        setupBedroomRV()
    }
    private fun setupBedroomData() {
        bedroomList.add(countModel(getString(R.string._1)))
        bedroomList.add(countModel(getString(R.string._2)))
        bedroomList.add(countModel(getString(R.string._3)))
        bedroomList.add(countModel(getString(R.string._4)))
        bedroomList.add(countModel(getString(R.string._5)))
        bedroomList.add(countModel("5+"))
    }

    private fun setupBedroomRV() {
        binding.bedroomCountRV.apply {
            layoutManager = LinearLayoutManager(
                this@BuyersFilterActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = CountAdapter(bedroomList)
        }
    }

    private fun setupData() {
        // 1. Construction Status Data
        constructionList.add(statusModel(getString(R.string.under_construction)))
        constructionList.add(statusModel(getString(R.string.new_launch)))
        constructionList.add(statusModel(getString(R.string.ready_to_move)))

        // 2. Property Type Data
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.co_op)))

        // 3. Property Category Data
        categoryList.add(statusModel(getString(R.string.studio)))
        categoryList.add(statusModel(getString(R.string.apartment)))
        categoryList.add(statusModel(getString(R.string.penthouse)))
        categoryList.add(statusModel(getString(R.string.bungalow)))
        categoryList.add(statusModel(getString(R.string.villa)))
        categoryList.add(statusModel(getString(R.string.farmhouse)))
        categoryList.add(statusModel(getString(R.string.serviced_apartment)))
        categoryList.add(statusModel(getString(R.string.duplex)))
        categoryList.add(statusModel(getString(R.string.single_family_home)))
        categoryList.add(statusModel(getString(R.string.multi_family_home)))
        categoryList.add(statusModel(getString(R.string.land)))
        categoryList.add(statusModel(getString(R.string.manufactured_home)))

        // 4. Listed By Data (From your new image)
        listedByList.add(statusModel(getString(R.string.agent)))
        listedByList.add(statusModel(getString(R.string.listed_by_owner)))
        listedByList.add(statusModel(getString(R.string.listed_by_builder)))

        // 3. Amenities Data
        amenitiesList.add(statusModel(getString(R.string.amenity_balcony)))
        amenitiesList.add(statusModel(getString(R.string.amenity_parking)))
        amenitiesList.add(statusModel(getString(R.string.amenity_furnished)))
        amenitiesList.add(statusModel(getString(R.string.amenity_wardrobes)))
        amenitiesList.add(statusModel(getString(R.string.amenity_pool)))
        amenitiesList.add(statusModel(getString(R.string.amenity_garden)))
        amenitiesList.add(statusModel(getString(R.string.amenity_gym)))
        amenitiesList.add(statusModel(getString(R.string.amenity_ac)))
        amenitiesList.add(statusModel(getString(R.string.amenity_appliances)))
        amenitiesList.add(statusModel(getString(R.string.amenity_bbq)))
        amenitiesList.add(statusModel(getString(R.string.amenity_add_more)))
    }

    private fun setupConstructionRV() {
        binding.ConstructionRV.apply {
            layoutManager = LinearLayoutManager(
                this@BuyersFilterActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = StatusAdapter(constructionList)
        }
    }

    private fun setupPropertyTypeRV() {
        binding.propertyRV.apply {
            layoutManager = LinearLayoutManager(
                this@BuyersFilterActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = StatusAdapter(propertyTypeList)
        }
    }

    private fun setupCategoryRV() {
        binding.propertyCategoryRV.apply {
            layoutManager = createFlexboxManager()
            adapter = StatusAdapter(categoryList)
        }
    }

    private fun setupListedByRV() {
        binding.listedRV.apply {
            layoutManager = LinearLayoutManager(
                this@BuyersFilterActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = StatusAdapter(listedByList)
        }
    }

    private fun setupAmenitiesRV() {
        binding.amenitiesRV.apply {
            layoutManager = createFlexboxManager()
            adapter = StatusAdapter(amenitiesList)
        }
    }

    private fun createFlexboxManager(): FlexboxLayoutManager {
        return FlexboxLayoutManager(this).apply {
            flexDirection = FlexDirection.ROW
            justifyContent = JustifyContent.FLEX_START
        }
    }
}
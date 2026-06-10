package com.app.property.ui.activities

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.adapter.agentFlowAdapter.FeatureAdapter
import com.app.property.adapter.agentFlowAdapter.FeatureModel
import com.app.property.adapter.agentFlowAdapter.PropertyTypeAdapter
import com.app.property.databinding.ActivityFilterBinding
import com.app.property.utils.setSafeOnClickListener
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager
import com.jaygoo.widget.OnRangeChangedListener
import com.jaygoo.widget.RangeSeekBar

class FilterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFilterBinding

    private val featureAdapter by lazy {
        FeatureAdapter()
    }

    private val propertyTypeAdapter by lazy {
        PropertyTypeAdapter()
    }

    private var values = listOf(
        1f, 2f, 2f, 3f, 0.5f, 3f,
        3f, 0.5f, 1f, 3f, 3f, 2f,
        0.5f, 2f, 1f, 2f, 1f, 3f, 2f,
        2f, 1f, 2f, 2f, 3f, 1f, 0.5f, 2f, 2f,
        3f, 2f, 2f, 1f, 2f, 1f, 2f
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFilterBinding.inflate(layoutInflater)
        setContentView(binding.root)


        setupClicks()
//        setupChart()
//        setupSeekBar()
        setupRecycler()
        setupPropertyRecycler()
    }

    private fun setupPropertyRecycler() {

        val flexboxLayoutManager = FlexboxLayoutManager(this).apply {
            flexDirection = FlexDirection.ROW
            flexWrap = FlexWrap.WRAP
        }

        binding.propertyTypeRV.layoutManager = flexboxLayoutManager
        binding.propertyTypeRV.adapter = propertyTypeAdapter
    }

    private fun setupRecycler() {
        binding.featuresRV.layoutManager = GridLayoutManager(this, 2)
        binding.featuresRV.adapter = featureAdapter

        val amenitiesList = listOf(
            "High-Speed Internet", "Meeting Rooms", "24/7 Security",
            "Reception", "Parking", "Power Backup", "Air Conditioning",
            "Cafeteria", "Near Metro/Transit", "Furnished"
        )

        val featureData = amenitiesList.mapIndexed { index, name ->
            FeatureModel(index, name, isSelected = index in listOf(0, 2, 4))
        }

        featureAdapter.submitList(featureData)
        featureAdapter.setOnItemClickListener { clickedItem ->
            val updatedList = featureAdapter.currentList.map {
                if (it.id == clickedItem.id) {
                    it.copy(isSelected = !it.isSelected)
                } else {
                    it
                }
            }
            featureAdapter.submitList(updatedList)

            if (!clickedItem.isSelected) {
                featureTypeFilter.add(clickedItem.name)
            } else {
                featureTypeFilter.remove(clickedItem.name)
            }
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        applyCL.setSafeOnClickListener {
            finish()
        }
    }

//    private fun setupChart() = with(binding.barChart) {
//        description.isEnabled = false
//        legend.isEnabled = false
//        axisLeft.isEnabled = false
//        axisRight.isEnabled = false
//        xAxis.isEnabled = false
//        setTouchEnabled(false)
//        setScaleEnabled(false)
//        setPinchZoom(false)
//        setDrawGridBackground(false)
//        setViewPortOffsets(0f, 0f, 0f, 0f)
//    }

//    private fun updateChart(start: Int, end: Int) {
//        val entries = ArrayList<BarEntry>()
//        val colors = ArrayList<Int>()
//        for (i in values.indices) {
//            entries.add(BarEntry(i.toFloat(), values[i]))
//            colors.add(
//                if (start >= 0 && i in start..end) Color.parseColor("#00C9BD")
//                else Color.LTGRAY
//            )
//        }
//        val dataSet = BarDataSet(entries, "").apply {
//            setDrawValues(false)
//            this.colors = colors
//        }
//        binding.barChart.data = BarData(dataSet).apply {
//            barWidth = 0.6f
//        }
//        binding.barChart.invalidate()
//    }
//
//    private fun setupSeekBar() {
//        val maxIndex = values.lastIndex.toFloat()
//        binding.rangeSeekBar.setRange(0f, maxIndex)
//        binding.rangeSeekBar.setProgress(0f, 0f)
//        updateChart(-1, -1)
//
//        binding.rangeSeekBar.setOnRangeChangedListener(object : OnRangeChangedListener {
//            override fun onRangeChanged(
//                view: RangeSeekBar,
//                leftValue: Float,
//                rightValue: Float,
//                isFromUser: Boolean
//            ) {
//                val start = leftValue.toInt()
//                val end = rightValue.toInt()
//
//                // Changed .setTxt to .text
//                binding.minimumTV.text = "$${(start * 2941.14).toInt()}"
//                binding.maximumTV.text = "$${(end * 2941.14).toInt()}"
//
//                minPriceFilter = if (leftValue > 0) (start * 2941.14).toInt().toString() else ""
//                maxPriceFilter = if (rightValue > 0) (end * 2941.14).toInt().toString() else ""
//
//                if (start == 0 && end == 0) updateChart(-1, -1)
//                else updateChart(start, end)
//            }
//
//            override fun onStartTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {}
//            override fun onStopTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {}
//        })
//    }

    // COMPANION OBJECT MUST BE INSIDE THE CLASS
    companion object {
        var sortByFilter = ""
        var destinationLatFilter = ""
        var destinationLngFilter = ""
        var startDateFilter = ""
        var endDateFilter = ""
        var minPriceFilter = ""
        var maxPriceFilter = ""
        var maxGroupSizeFilter = ""
        var tripTypeFilter = ""
        var hostTypeFilter = mutableListOf<String>()
        var featureTypeFilter = mutableListOf<String>()
        var destinationFilters = mutableListOf<Destination>()

        fun resetFilters() {
            sortByFilter = ""
            destinationLatFilter = ""
            destinationLngFilter = ""
            startDateFilter = ""
            endDateFilter = ""
            minPriceFilter = ""
            maxPriceFilter = ""
            maxGroupSizeFilter = ""
            tripTypeFilter = ""
            hostTypeFilter.clear()
            featureTypeFilter.clear()
            destinationFilters.clear()
        }
    }
}

// Data class can be outside or inside
data class Destination(
    val latitude: String,
    val longitude: String
)
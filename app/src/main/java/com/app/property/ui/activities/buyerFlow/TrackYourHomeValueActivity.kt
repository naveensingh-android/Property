package com.app.property.ui.activities.buyerFlow

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.MyPropertiesAdapter
import com.app.property.databinding.ActivityTrackYourHomeValueBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.ValueFormatter

class TrackYourHomeValueActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityTrackYourHomeValueBinding.inflate(layoutInflater)
    }

    private val propertiesAdapter by lazy {
        MyPropertiesAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupTabs()
        setupClicks()
        setupMarketRiseChart()
    }

    private fun setupRecyclerView() = with(binding) {
        listingHistoryRV.apply {
            layoutManager = LinearLayoutManager(this@TrackYourHomeValueActivity)
            adapter = propertiesAdapter
        }

        propertiesAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupTabs() {
        selectActiveTab()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        activeTab.setOnClickListener {
            selectActiveTab()
        }

        pastTab.setOnClickListener {
            selectPastTab()
        }
    }

    private fun selectActiveTab() = with(binding) {
        activeTab.setTextColor(ContextCompat.getColor(this@TrackYourHomeValueActivity, R.color.light_sky_color))
        pastTab.setTextColor(ContextCompat.getColor(this@TrackYourHomeValueActivity, R.color.grey1))

        indicatorActive.visibility = View.VISIBLE
        indicatorPast.visibility = View.INVISIBLE
    }

    private fun selectPastTab() = with(binding) {
        activeTab.setTextColor(ContextCompat.getColor(this@TrackYourHomeValueActivity, R.color.grey1))
        pastTab.setTextColor(ContextCompat.getColor(this@TrackYourHomeValueActivity, R.color.light_sky_color))

        indicatorActive.visibility = View.INVISIBLE
        indicatorPast.visibility = View.VISIBLE
    }

    private fun setupMarketRiseChart() = with(binding) {
        val context = this@TrackYourHomeValueActivity

        val entries = ArrayList<Entry>().apply {
            add(Entry(1f, 5f))
            add(Entry(2f, 10f))
            add(Entry(3f, 14f))
            add(Entry(4f, 16f))
            add(Entry(5f, 18f))
            add(Entry(6f, 24f))
            add(Entry(7f, 40f))
        }

        val tealColor = ContextCompat.getColor(context, R.color.chart_teal)
        val textGreyColor = ContextCompat.getColor(context, R.color.chart_text_grey)
        val gridGreyColor = ContextCompat.getColor(context, R.color.chart_grid_grey)

        val dataSet = LineDataSet(entries, context.getString(R.string.market_rise_trend)).apply {
            color = tealColor
            setCircleColor(tealColor)
            circleRadius = 5f
            setDrawCircleHole(false)
            lineWidth = 2.5f
            setDrawValues(false)
            mode = LineDataSet.Mode.CUBIC_BEZIER
            isHighlightEnabled = false
        }

        marketLineChart.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            legend.isEnabled = false
            setTouchEnabled(false)
            setScaleEnabled(false)
            setPinchZoom(false)
            setExtraOffsets(10f, 10f, 10f, 10f)

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                textColor = textGreyColor

                gridColor = gridGreyColor
                gridLineWidth = 1f
                enableGridDashedLine(10f, 10f, 0f)

                axisLineColor = Color.TRANSPARENT
                granularity = 1f
                labelCount = 7
                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        val yearValue = value.toInt()
                        return if (yearValue in 1..7) {
                            context.getString(R.string.year_format, yearValue)
                        } else {
                            ""
                        }
                    }
                }
            }

            axisLeft.apply {
                textColor = textGreyColor

                gridColor = gridGreyColor
                gridLineWidth = 1f
                enableGridDashedLine(10f, 10f, 0f)

                axisLineColor = Color.TRANSPARENT
                axisMinimum = 0f
                axisMaximum = 50f
                setLabelCount(6, true)
                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return "${value.toInt()}%"
                    }
                }
            }

            axisRight.isEnabled = false

            invalidate()
        }
    }
}
package com.app.property.ui.activities.buyerFlow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.PropertyListAdapter
import com.app.property.databinding.ActivityAirbnbBinding

class AirbnbActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityAirbnbBinding.inflate(layoutInflater)
    }

    private val propertyAdapter by lazy {
        PropertyListAdapter{  clickedProperty ->
            val intent = Intent(this@AirbnbActivity , AirbnbDetailActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
        loadDummyData()
    }

    private fun setupRecyclerView() = with(binding) {
        propertyListRV.apply {
            layoutManager = LinearLayoutManager(this@AirbnbActivity)
            adapter = propertyAdapter
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }

    private fun loadDummyData() {
        val dummyList = listOf(
            PropertyModel(
                id = 1,
                mainImageRes = R.drawable.ic_property_placeholder1,
                secondaryImageRes = R.drawable.ic_property_placeholder1,
                size = "2100 sq.ft",
                title = "4 Duplex (Single Family)",
                location = "Upper East Side, New York",
                price = "$5,700"
            ),
            PropertyModel(
                id = 2,
                mainImageRes = R.drawable.ic_property_placeholder1,
                secondaryImageRes = R.drawable.ic_property_placeholder1,
                size = "1950 sq.ft",
                title = "4 Apartment (Double Family)",
                location = "Long Island City, New York",
                price = "$4,150"
            )
        )
        propertyAdapter.submitList(dummyList)
    }
}

data class PropertyModel(
    val id: Int,
    val mainImageRes: Int,       // Added for main display view
    val secondaryImageRes: Int,  // Added for partial off-screen view
    val size: String,
    val title: String,
    val location: String,
    val price: String
)
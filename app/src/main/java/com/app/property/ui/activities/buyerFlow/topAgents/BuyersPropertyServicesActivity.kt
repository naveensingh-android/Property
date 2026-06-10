package com.app.property.ui.activities.buyerFlow.topAgents

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.PropertyServiceAdapter
import com.app.property.dataModel.PropertyService
import com.app.property.databinding.ActivityBuyersPropertyServicesBinding

class BuyersPropertyServicesActivity : AppCompatActivity() {

    private val binding: ActivityBuyersPropertyServicesBinding by lazy {
        ActivityBuyersPropertyServicesBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        initRecyclerView()
    }

    private fun initRecyclerView() {

        val serviceList = listOf(
            PropertyService(1, "Home Cleaning", R.drawable.ic_home_cleaning_image),
            PropertyService(2, "Plumbing Repairs", R.drawable.ic_home_cleaning_image),
            PropertyService(3, "Pest Control", R.drawable.ic_home_cleaning_image),
            PropertyService(4, "Electrical Work", R.drawable.ic_home_cleaning_image),
            PropertyService(5, "Moving & Packing", R.drawable.ic_home_cleaning_image),
            PropertyService(6, "HVAC Services", R.drawable.ic_home_cleaning_image)
        )

        val adapter = PropertyServiceAdapter(serviceList) { selectedItem ->
            val intent = Intent(this@BuyersPropertyServicesActivity , NearVendorsActivity::class.java)
            startActivity(intent)
        }
        binding.propertyServicesRV.apply {
            layoutManager = GridLayoutManager(this@BuyersPropertyServicesActivity, 2)
            this.adapter = adapter
        }
    }
}
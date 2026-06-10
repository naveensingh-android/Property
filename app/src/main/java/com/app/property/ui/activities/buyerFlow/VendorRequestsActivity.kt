package com.app.property.ui.activities.buyerFlow

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.VendorRequestsAdapter
import com.app.property.databinding.ActivityVendorRequestsBinding
import com.app.property.ui.activities.DetailActivity
import com.app.property.ui.activities.YourListedPropertiesViewActivity
import com.app.property.utils.setSafeOnClickListener

class VendorRequestsActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityVendorRequestsBinding.inflate(layoutInflater)
    }

    private val vendorAdapter by lazy {
        VendorRequestsAdapter { clickedItem ->
            val intent = Intent(this@VendorRequestsActivity, DetailActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecyclerView()
        setupClicks()
        selectTab(0)
    }

    private fun setupRecyclerView() {
        binding.vendorRequestsRV.adapter = vendorAdapter
    }

    private fun setupClicks() = with(binding) {


        backIV.setOnClickListener {
            finish()
        }

        sentRequestTab.setOnClickListener { selectTab(0) }
        activeTab.setOnClickListener { selectTab(1) }
        closedTab.setOnClickListener { selectTab(2) }
    }

    private fun selectTab(position: Int) = with(binding) {
        val activeColor = ContextCompat.getColor(this@VendorRequestsActivity, R.color.light_sky_color)
        val inactiveColor = ContextCompat.getColor(this@VendorRequestsActivity, R.color.grey1)

        sentRequestTab.setTextColor(if (position == 0) activeColor else inactiveColor)
        activeTab.setTextColor(if (position == 1) activeColor else inactiveColor)
        closedTab.setTextColor(if (position == 2) activeColor else inactiveColor)

        indicatorSent.visibility = if (position == 0) View.VISIBLE else View.INVISIBLE
        indicatorDead.visibility = if (position == 1) View.VISIBLE else View.INVISIBLE
        indicatorCompleted.visibility = if (position == 2) View.VISIBLE else View.INVISIBLE

        vendorAdapter.updateTab(position)
        updateRecyclerViewData()
    }

    private fun updateRecyclerViewData() {
        val dummyList = listOf(0, 1, 2, 3,4,5,6,7,8)
        vendorAdapter.submitList(dummyList)
    }


    }

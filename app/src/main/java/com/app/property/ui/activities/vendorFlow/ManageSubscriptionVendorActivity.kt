package com.app.property.ui.activities.vendorFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivityManageSubscriptionVendorBinding
import com.app.property.utils.setSafeOnClickListener

class ManageSubscriptionVendorActivity : AppCompatActivity() {

    private val binding: ActivityManageSubscriptionVendorBinding by lazy {
        ActivityManageSubscriptionVendorBinding.inflate(layoutInflater)
    }

    private var selectedPlanIndex = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupClicks()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        plan1CL.setSafeOnClickListener {
            updatePlanSelection(1)
        }

        plan2CL.setSafeOnClickListener {
            updatePlanSelection(2)
        }

        plan3CL.setSafeOnClickListener {
            updatePlanSelection(3)
        }

        upgradeTV.setSafeOnClickListener {
            finish()
        }
    }

    private fun updatePlanSelection(index: Int) = with(binding) {
        selectedPlanIndex = index

        plan1CheckIV.setImageResource(R.drawable.ic_circle_unselected)
        plan2CheckIV.setImageResource(R.drawable.ic_circle_unselected)
        plan3CheckIV.setImageResource(R.drawable.ic_circle_unselected)

        when (index) {
            1 -> plan1CheckIV.setImageResource(R.drawable.ic_circle_selected)
            2 -> plan2CheckIV.setImageResource(R.drawable.ic_circle_selected)
            3 -> plan3CheckIV.setImageResource(R.drawable.ic_circle_selected)
        }
    }
}
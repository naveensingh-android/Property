package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivityManageSubscriptionBinding
import com.app.property.utils.setSafeOnClickListener

class ManageSubscriptionActivity : AppCompatActivity() {

    private val binding: ActivityManageSubscriptionBinding by lazy {
        ActivityManageSubscriptionBinding.inflate(layoutInflater)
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

        monthlyPlanCL.setSafeOnClickListener {
            updateSubscriptionSelection(1)
        }

        yearlyPlanCL.setSafeOnClickListener {
            updateSubscriptionSelection(2)
        }

        upgradeTV.setSafeOnClickListener {
            finish()
        }
    }

    private fun updateSubscriptionSelection(index: Int) = with(binding) {
        selectedPlanIndex = index

        if (index == 1) {
            monthlyCheckIV.setImageResource(R.drawable.ic_circle_selected)
            yearlyCheckIV.setImageResource(R.drawable.ic_circle_unselected)
        } else {
            monthlyCheckIV.setImageResource(R.drawable.ic_circle_unselected)
            yearlyCheckIV.setImageResource(R.drawable.ic_circle_selected)
        }
    }
}
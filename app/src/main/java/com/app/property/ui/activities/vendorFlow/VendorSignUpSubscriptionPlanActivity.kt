package com.app.property.ui.activities.vendorFlow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivityVendorSignUpSubscriptionPlanBinding
import com.app.property.ui.activities.basicAuth.VendorFlowBottomNavActivity
import com.app.property.utils.setSafeOnClickListener

class VendorSignUpSubscriptionPlanActivity : AppCompatActivity() {

    private val binding: ActivityVendorSignUpSubscriptionPlanBinding by lazy {
        ActivityVendorSignUpSubscriptionPlanBinding.inflate(layoutInflater)
    }
    private var selectedPlan = "FREE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupDefaultSelection()
        setupClicks()
    }

    private fun setupDefaultSelection() {
        selectPlan("FREE")
    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }

        signUpTV.setSafeOnClickListener {
            val intent = Intent(this@VendorSignUpSubscriptionPlanActivity,
                VendorFlowBottomNavActivity::class.java)
            intent.putExtra("SHOW_LEAD_DIALOG", true)
            startActivity(intent)
        }

        freePlanCL.setOnClickListener {
            selectPlan("FREE")
        }

        monthlyPlanCL.setOnClickListener {
            selectPlan("MONTHLY")
        }

        yearlyPlanCL.setOnClickListener {
            selectPlan("YEARLY")
        }

        proPlanCL.setOnClickListener {
            selectPlan("PRO")
        }
    }

    private fun selectPlan(plan: String) = with(binding) {
        selectedPlan = plan

        freeCheckIV.setImageResource(R.drawable.ic_circle_unselected)
        monthlyPlanIV.setImageResource(R.drawable.ic_circle_unselected)
        yearlyPlanIV.setImageResource(R.drawable.ic_circle_unselected)
        proPlanIV.setImageResource(R.drawable.ic_circle_unselected)

        when (plan) {
            "FREE" -> freeCheckIV.setImageResource(R.drawable.ic_circle_selected)
            "MONTHLY" -> monthlyPlanIV.setImageResource(R.drawable.ic_circle_selected)
            "YEARLY" -> yearlyPlanIV.setImageResource(R.drawable.ic_circle_selected)
            "PRO" -> proPlanIV.setImageResource(R.drawable.ic_circle_selected)
        }
    }
}
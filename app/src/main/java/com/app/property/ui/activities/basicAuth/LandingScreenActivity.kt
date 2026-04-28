package com.app.property.ui.activities.basicAuth

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityLandingScreenBinding

class LandingScreenActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_FLOW_TYPE = "extra_flow_type"
        const val FLOW_AGENT = "agent"
        const val FLOW_VENDOR = "vendor"
        const val FLOW_BUYER = "buyer"
    }

    private val binding: ActivityLandingScreenBinding by lazy {
        ActivityLandingScreenBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setUpClicks()
    }

    private fun setUpClicks() {
        with(binding) {
            continueAgentTV.setOnClickListener {
                navigateToLogin(FLOW_AGENT)
            }

            continueVendorTV.setOnClickListener {
                navigateToLogin(FLOW_VENDOR)
            }
            continueBuyerSellerTV.setOnClickListener {
//                navigateToLogin(FLOW_BUYER)
            }
        }
    }

    private fun navigateToLogin(flowType: String) {
        val intent = Intent(this@LandingScreenActivity, LoginActivity::class.java)
        intent.putExtra(EXTRA_FLOW_TYPE, flowType)
        startActivity(intent)
    }
}
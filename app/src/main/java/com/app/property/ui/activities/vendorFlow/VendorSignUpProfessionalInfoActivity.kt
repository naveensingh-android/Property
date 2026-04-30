package com.app.property.ui.activities.vendorFlow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.LocationAdapter
import com.app.property.databinding.ActivityVendorSignUpProfessionalInfoBinding
import com.app.property.databinding.BottomsheetSelectServiceAreaBinding
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showBottomSheetDialogFullScreen

class VendorSignUpProfessionalInfoActivity : AppCompatActivity() {

    private val binding: ActivityVendorSignUpProfessionalInfoBinding by lazy {
        ActivityVendorSignUpProfessionalInfoBinding.inflate(layoutInflater)
    }

    private var currentFlow: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        currentFlow = intent.getStringExtra(LandingScreenActivity.EXTRA_FLOW_TYPE)
        setupClicks()
    }
    private fun setupClicks() = with(binding) {
        serviceAreasTV.setSafeOnClickListener {
            openSelectServiceAreaBottomSheet()
        }

        backIV.setOnClickListener {
            finish()
        }
        continueTV.setSafeOnClickListener {
            val intent = Intent(this@VendorSignUpProfessionalInfoActivity, VendorSignUpSubscriptionPlanActivity::class.java)
            intent.putExtra(LandingScreenActivity.EXTRA_FLOW_TYPE, currentFlow)
            startActivity(intent)
        }
    }

    private fun openSelectServiceAreaBottomSheet() {
        showBottomSheetDialogFullScreen(
            this,
            BottomsheetSelectServiceAreaBinding::inflate
        ) { sheetBinding, dialog ->

            val locationAdapter = LocationAdapter()

            sheetBinding.locationRV.apply {
                layoutManager = LinearLayoutManager(this@VendorSignUpProfessionalInfoActivity)
                adapter = locationAdapter
            }

            val dummyLocations = listOf(
                "Long Island University Brooklyn Campus",
                "New York University Manhattan",
                "Brooklyn Heights Promenade",
                "Central Park West Area",
                "Statue of Liberty Park",
                "Empire State Building Area"
            )

            locationAdapter.submitList(dummyLocations)

            sheetBinding.backIV.setSafeOnClickListener {
                dialog.dismiss()
            }

            sheetBinding.doneTV.text = "Done"
            sheetBinding.doneTV.setSafeOnClickListener {
                val selectedList = locationAdapter.getSelectedItems()
                if (selectedList.isNotEmpty()) {
                    val joinedItems = selectedList.joinToString(", ")
                    binding.serviceAreasTV.text = joinedItems
                } else {
                    binding.serviceAreasTV.text = ""
                    binding.serviceAreasTV.hint = "Select Service Area"
                }
                dialog.dismiss()
            }
        }
    }
}
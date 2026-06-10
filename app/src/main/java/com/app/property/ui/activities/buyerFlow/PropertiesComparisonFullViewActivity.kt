package com.app.property.ui.activities.buyerFlow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.PropertiesComparisonFullViewAdapter
import com.app.property.databinding.ActivityPropertiesComparisonFullViewBinding
import com.app.property.databinding.DeleteAccountBottomsheetBinding
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.google.android.material.bottomsheet.BottomSheetDialog

class PropertiesComparisonFullViewActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityPropertiesComparisonFullViewBinding.inflate(layoutInflater)
    }

    private lateinit var propertiesComparisonFullViewAdapter: PropertiesComparisonFullViewAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecyclerView()
        setupClicks()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
        saveComparisonTV.setOnClickListener {
            showComparisonSavedDialog()
        }
    }

    private fun showComparisonSavedDialog() {

        val dialog = android.app.Dialog(this)

        val view = layoutInflater.inflate(
            R.layout.bottomsheet_comparison_saved,
            null
        )

        dialog.setContentView(view)

        dialog.window?.apply {
            setBackgroundDrawableResource(android.R.color.transparent)
            setLayout(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        dialog.setCancelable(true)

        val okayTV = view.findViewById<TextView>(R.id.okayTV)

        okayTV.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }



    private fun setupRecyclerView() = with(binding) {
        propertiesComparisonFullViewAdapter = PropertiesComparisonFullViewAdapter()

        propertiesComparisonRV.apply {
            layoutManager = LinearLayoutManager(this@PropertiesComparisonFullViewActivity)
            adapter = propertiesComparisonFullViewAdapter
        }

        propertiesComparisonFullViewAdapter.submitList((0..2).toList())
    }
}
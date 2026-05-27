package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.buyerFlowAdapter.HidePropertiesAdapter
import com.app.property.databinding.ActivityHidePropertiesBinding
import com.app.property.databinding.UnhidePropertyBottomsheetBinding
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showBottomSheetDialog1

class HidePropertiesActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityHidePropertiesBinding.inflate(layoutInflater)
    }

    private lateinit var hidePropertiesAdapter: HidePropertiesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setUpClicks()
    }

    private fun setUpClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }

    private fun showUnhidePropertiesBottomSheet() {
        showBottomSheetDialog1(
            this,
            UnhidePropertyBottomsheetBinding::inflate
        ) { sheetBinding, dialog ->

            sheetBinding.cancelTV.setSafeOnClickListener {
                dialog.dismiss()
            }

            sheetBinding.unhideTV.setSafeOnClickListener {
                dialog.dismiss()
            }
        }
    }

    private fun setupRecyclerView() {
        hidePropertiesAdapter = HidePropertiesAdapter {
            showUnhidePropertiesBottomSheet()
        }

        binding.hidePropertyRV.apply {
            layoutManager = LinearLayoutManager(this@HidePropertiesActivity)
            adapter = hidePropertiesAdapter
        }

        hidePropertiesAdapter.submitList((0..3).toList())
    }
}
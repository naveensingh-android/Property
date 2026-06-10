package com.app.property.ui.activities.buyerFlow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.PostPurchaseTabsAdapter
import com.app.property.adapter.buyerFlowAdapter.PostPurchaseDataAdapter
import com.app.property.dataModel.PostPurchaseTab
import com.app.property.databinding.ActivityPostPurchaseHomeownerBinding
import com.app.property.databinding.BottomDeletePostBinding
import com.app.property.databinding.BottomOptionBinding
import com.app.property.databinding.DeleteAccountBottomsheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialog

class PostPurchaseHomeownerActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityPostPurchaseHomeownerBinding.inflate(layoutInflater)
    }

    private lateinit var tabsAdapter: PostPurchaseTabsAdapter
    private lateinit var dataAdapter: PostPurchaseDataAdapter

    private val tabList = mutableListOf(
        PostPurchaseTab(1, "Home Maintenance Planner", isSelected = true),
        PostPurchaseTab(2, "Home Value Tracker", isSelected = false),
        PostPurchaseTab(3, "Property Service Management", isSelected = false)
    )

    private val staticCardData = List(4) {
        "UrbanFix Masters has sent you a quotation for AC Unit Maintenance. Review and confirm to proceed."
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() {
        tabsAdapter = PostPurchaseTabsAdapter { selectedTab ->
            handleTabSelection(selectedTab)
        }
        binding.postPurchaseRV.adapter = tabsAdapter
        tabsAdapter.submitList(tabList.map { it.copy() })

        dataAdapter = PostPurchaseDataAdapter{ clickedItem ->
            showOptionsBottomSheet(clickedItem)
        }
        binding.postPurchaseDataRV.adapter = dataAdapter
        dataAdapter.submitList(staticCardData)
    }
    private fun showOptionsBottomSheet(item: String) {
        val bottomSheetBinding = BottomOptionBinding.inflate(layoutInflater)

        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        dialog.setContentView(bottomSheetBinding.root)

        bottomSheetBinding.editCL.setOnClickListener {
            dialog.dismiss()
        }

        bottomSheetBinding.deleteCL.setOnClickListener {
            dialog.dismiss()
            showDeleteConfirmationDialog(item)
        }

        dialog.show()
    }
    private fun showDeleteConfirmationDialog(item: String) {
        val bottomBinding = BottomDeletePostBinding.inflate(layoutInflater)

        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        dialog.setContentView(bottomBinding.root)

        bottomBinding.cancelTV.setOnClickListener {
            dialog.dismiss()
        }

        bottomBinding.deleteTV.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()
    }
    private fun handleTabSelection(selectedTab: PostPurchaseTab) {
        tabList.forEach { tab ->
            tab.isSelected = (tab.id == selectedTab.id)
        }

        tabsAdapter.submitList(tabList.map { it.copy() })

        when(selectedTab.id) {
            1 -> { }
            2 -> {  }
            3 -> {  }
        }
    }

    private fun setupClicks() = with(binding) {

        addButtonIV.setOnClickListener {
            val intent = Intent(this@PostPurchaseHomeownerActivity ,
                AddHomeMaintenancePlannerActivity::class.java)
            startActivity(intent)
        }
        backIV.setOnClickListener {
            finish()
        }
    }
}
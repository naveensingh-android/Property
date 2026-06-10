package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.adapter.buyerFlowAdapter.FinanceTaxAdapter
import com.app.property.adapter.buyerFlowAdapter.UtilityFinanceAdapter
import com.app.property.databinding.ActivityUtilityFinancePaymentsBinding

class UtilityFinancePaymentsActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityUtilityFinancePaymentsBinding.inflate(layoutInflater)
    }

    private val utilityFinanceAdapter by lazy {
        UtilityFinanceAdapter()
    }

    private val financeTaxAdapter by lazy {
        FinanceTaxAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerViews()
        setupClicks()
    }

    private fun setupRecyclerViews() = with(binding) {
        utilityFinanceRV.layoutManager = GridLayoutManager(this@UtilityFinancePaymentsActivity, 3)
        utilityFinanceRV.adapter = utilityFinanceAdapter
        utilityFinanceAdapter.submitList(listOf(1, 2, 3, 4, 5, 6))

        financeTaxRV.layoutManager = GridLayoutManager(this@UtilityFinancePaymentsActivity, 3)
        financeTaxRV.adapter = financeTaxAdapter
        financeTaxAdapter.submitList(listOf(1, 2, 3, 4, 5))
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.ReceivedQuotationAdapter
import com.app.property.databinding.ActivityVendorDetailBinding

class VendorDetailActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityVendorDetailBinding.inflate(layoutInflater)
    }

    private val receivedQuotationAdapter by lazy {
        ReceivedQuotationAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(binding.root)
        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() = with(binding) {

        receivedQuotationRV.layoutManager = LinearLayoutManager(this@VendorDetailActivity)

        receivedQuotationRV.adapter = receivedQuotationAdapter

        receivedQuotationAdapter.submitList(
            listOf(1, 2, 3, 4)
        )
    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }
    }
}
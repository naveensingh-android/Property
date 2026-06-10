package com.app.property.ui.activities.buyerFlow.buyPropertiesDetail

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.buyerFlowAdapter.ReviewAdapter
import com.app.property.dataModel.ReviewModel
import com.app.property.databinding.ActivityBuyersWriteReviewBinding

class BuyersWriteReviewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuyersWriteReviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBuyersWriteReviewBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        setClicks()
        setupReviewList()
    }
    private fun setClicks(){
        binding.apply {
            backIV.setOnClickListener {
                finish()
            }
            submitTV.setOnClickListener {
                finish()
            }
        }
    }


    private fun setupReviewList() {
        val reviewItems = listOf(
            ReviewModel("Conditions", "Build quality, system reliability, and recent upgrades", 0f),
            ReviewModel("Safety", "Safety levels, recent issues, and natural hazard risks", 0f),
            ReviewModel("Value", "Pricing, future growth, and value for money", 0f)
        )

        val adapter = ReviewAdapter(reviewItems)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@BuyersWriteReviewActivity)
            this.adapter = adapter
            setHasFixedSize(true)
        }
    }
}
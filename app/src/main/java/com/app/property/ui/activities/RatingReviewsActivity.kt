package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.RatingReviewsAdapter
import com.app.property.databinding.ActivityRatingReviewsBinding
import com.app.property.utils.setSafeOnClickListener

class RatingReviewsActivity : AppCompatActivity() {

    private val binding: ActivityRatingReviewsBinding by lazy {
        ActivityRatingReviewsBinding.inflate(layoutInflater)
    }

    private val reviewsAdapter by lazy { RatingReviewsAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        initRecyclerView()
        setupClicks()
    }

    private fun initRecyclerView() = with(binding.ratingReviewsRV) {
        layoutManager = LinearLayoutManager(this@RatingReviewsActivity)
        adapter = reviewsAdapter
        // Since we hardcoded the size in the adapter,
        // we submit an empty list just to trigger the lifecycle
        reviewsAdapter.submitList(List(4) { Any() })
    }

    private fun setupClicks() = with(binding) {
        backIV.setSafeOnClickListener {
            finish()
        }
    }
}
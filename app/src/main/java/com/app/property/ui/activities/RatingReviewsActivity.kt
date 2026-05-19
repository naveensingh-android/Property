package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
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
        setUpRating()
        initRecyclerView()
        setupClicks()
    }
    private fun setUpRating() = with(binding) {
        val skyWhite = ContextCompat.getColor(this@RatingReviewsActivity, R.color.sky_white1)
        val selectedRed = ContextCompat.getColor(this@RatingReviewsActivity, R.color.yellow_color)

        ratingView.apply {
            setColors(emptyColor = skyWhite, filledColor = selectedRed)
            setRating(4.0f)
        }
    }

    private fun initRecyclerView() = with(binding.ratingReviewsRV) {
        layoutManager = LinearLayoutManager(this@RatingReviewsActivity)
        adapter = reviewsAdapter

        reviewsAdapter.submitList(List(4) { Any() })
    }

    private fun setupClicks() = with(binding) {
        backIV.setSafeOnClickListener {
            finish()
        }
    }
}
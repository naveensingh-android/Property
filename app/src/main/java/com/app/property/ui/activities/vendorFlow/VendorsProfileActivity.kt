package com.app.property.ui.activities.vendorFlow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.PortfolioAdapter
import com.app.property.adapter.agentFlowAdapter.PortfolioItem
import com.app.property.adapter.agentFlowAdapter.RatingReviewsAdapter
import com.app.property.databinding.ActivityVendorsProfileBinding
import com.app.property.ui.activities.RequestServiceActivity
import com.app.property.utils.setSafeOnClickListener

class VendorsProfileActivity : AppCompatActivity() {

    private val binding: ActivityVendorsProfileBinding by lazy {
        ActivityVendorsProfileBinding.inflate(layoutInflater)
    }

    private lateinit var portfolioAdapter: PortfolioAdapter
    private lateinit var ratingAdapter: RatingReviewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(binding.root)
        setUpRating()
        initViews()
        setupClicks()
    }


    private fun setUpRating() = with(binding) {
        val skyWhite = ContextCompat.getColor(this@VendorsProfileActivity, R.color.sky_white1)
        val selectedRed = ContextCompat.getColor(this@VendorsProfileActivity, R.color.yellow_color)

        ratingView.apply {
            setColors(emptyColor = skyWhite, filledColor = selectedRed)
            setRating(4.0f)
        }
    }

    private fun initViews() = with(binding) {
        portfolioAdapter = PortfolioAdapter { item ->
            val intent = if (item.isVideo) {
                Intent(this@VendorsProfileActivity, VideoActivity::class.java)
            } else {
                Intent(this@VendorsProfileActivity, ImageActivity::class.java)
            }
            startActivity(intent)
        }
        portfolioRV.adapter = portfolioAdapter

        val portfolioList = listOf(
            PortfolioItem(1, R.drawable.ic_plumber_img, "Photos", false),
            PortfolioItem(2, R.drawable.ic_plumber_img, "Videos", true)
        )
        portfolioAdapter.submitList(portfolioList)

        ratingAdapter = RatingReviewsAdapter()
        reviewRV.apply {
            layoutManager = LinearLayoutManager(
                this@VendorsProfileActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = ratingAdapter
        }

        ratingAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {
        requestServiceTV.setOnClickListener {
            val intent = Intent(this@VendorsProfileActivity , RequestServiceActivity::class.java)
            startActivity(intent)
        }

        backIV.setOnClickListener {
            finish()
        }

        requestServiceTV.setSafeOnClickListener {
            val intent = Intent(this@VendorsProfileActivity, RequestServiceActivity::class.java)
            startActivity(intent)
        }

    }
}
package com.app.property.ui.activities.buyerFlow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.PropertyDetailAdapter
import com.app.property.databinding.ActivityBuyPropertiesDetailBinding
import com.app.property.utils.setSafeOnClickListener

class BuyPropertiesDetailActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityBuyPropertiesDetailBinding.inflate(layoutInflater)
    }
    private var isLiked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
        setupRecycler()
    }

    private fun setupClicks() = with(binding) {

        askViaCL.setSafeOnClickListener {
            val intent = Intent(this@BuyPropertiesDetailActivity, ChatWithAIActivity::class.java)
            startActivity(intent)
        }

        shareIV.setOnClickListener {
            sharePropertyDetails()
        }

        likeIV.setOnClickListener {
            isLiked = !isLiked

            if (isLiked) {
                likeIV.setImageResource(R.drawable.ic_heart_red)
                likeIV.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100).withEndAction {
                    likeIV.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100).start()
                }.start()
            } else {
                likeIV.setImageResource(R.drawable.ic_like_heart)
            }
        }
    }


    private fun sharePropertyDetails() {
        val propertyTitle = "Luxurious 10-bedroom villa in Staten Island"
        val shareMessage = "Check out this amazing property: $propertyTitle\n\nDownload our app to see more details!"

        val shareIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(android.content.Intent.EXTRA_SUBJECT, "Property Detail")
            putExtra(android.content.Intent.EXTRA_TEXT, shareMessage)
        }

        startActivity(android.content.Intent.createChooser(shareIntent, "Share via"))
    }


    private fun setupRecycler() = with(binding) {
        propertyDetailRV.apply {
            layoutManager = LinearLayoutManager(this@BuyPropertiesDetailActivity)
            adapter = PropertyDetailAdapter()
        }
    }
}
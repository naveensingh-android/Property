package com.app.property.ui.activities.vendorFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.FavoritesAdapter
import com.app.property.databinding.ActivityFavoriteBinding

class FavoriteActivity : AppCompatActivity() {

    private val binding: ActivityFavoriteBinding by lazy {
        ActivityFavoriteBinding.inflate(layoutInflater)
    }

    private val mAdapter by lazy { FavoritesAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupUI()
        setupClicks()
    }

    private fun setupUI() = with(binding) {
        favoritesRV.apply {
            layoutManager = LinearLayoutManager(this@FavoriteActivity)
            adapter = mAdapter
        }

        mAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
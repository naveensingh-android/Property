package com.app.property.ui.activities.vendorFlow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.SearchPlacesAdapter
import com.app.property.databinding.ActivitySearchScreenBinding
import com.app.property.ui.activities.OthersAgentViewDetailActivity

class SearchScreenActivity : AppCompatActivity() {

    private val binding: ActivitySearchScreenBinding by lazy {
        ActivitySearchScreenBinding.inflate(layoutInflater)
    }

    private val searchAdapter by lazy {
        SearchPlacesAdapter { item ->
            openDetailsScreen(item)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        initRecyclerView()
        setupClicks()
    }

    private fun initRecyclerView() = with(binding) {
        searchPlacesRV.apply {
            layoutManager = LinearLayoutManager(this@SearchScreenActivity)
            adapter = searchAdapter
        }

        // Dummy data
        searchAdapter.submitList(
            listOf("Item1", "Item2", "Item3", "Item4")
        )
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        clearTV.setOnClickListener {
        }
    }

    private fun openDetailsScreen(item: String) {
        val intent = Intent(this, OthersAgentViewDetailActivity::class.java)
        startActivity(intent)
    }
}
package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.adapter.buyerFlowAdapter.CoversSelectionAdapter
import com.app.property.databinding.ActivityGetHomeProtectionNowBinding

class GetHomeProtectionNowActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityGetHomeProtectionNowBinding.inflate(layoutInflater)
    }

    private val coversSelectionAdapter by lazy {
        CoversSelectionAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() = with(binding) {
        val gridLayoutManager = GridLayoutManager(this@GetHomeProtectionNowActivity, 3, GridLayoutManager.VERTICAL, false)

        gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return 1
            }
        }

        coversSelectionRV.layoutManager = GridLayoutManager(this@GetHomeProtectionNowActivity, 2)
        coversSelectionRV.adapter = coversSelectionAdapter

        coversSelectionAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
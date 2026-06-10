package com.app.property.ui.activities.buyerFlow.buyPropertiesDetail

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.RatingReviewsAdapter
import com.app.property.adapter.buyerFlowAdapter.ConditionAdapter
import com.app.property.dataModel.ConditionModel
import com.app.property.databinding.ActivityBuyersPropertyRatingBinding

class BuyersPropertyRatingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuyersPropertyRatingBinding
    private lateinit var conditionAdapter: ConditionAdapter
    private val reviewsAdapter by lazy { RatingReviewsAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize View Binding
        binding = ActivityBuyersPropertyRatingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initRecyclerView()
        initAdapter()
    }
    private fun initRecyclerView() = with(binding.ratingReviewsRV) {
        layoutManager = LinearLayoutManager(this@BuyersPropertyRatingActivity)
        adapter = reviewsAdapter
        reviewsAdapter.submitList(List(4) { Any() })
    }
    private fun initAdapter() {
        val ratingList = listOf(
            ConditionModel(1, "Conditions", "4.5/5", R.drawable.ic_condition_icon),
            ConditionModel(2, "Safety", "4.5/5", R.drawable.ic_condition_icon),
            ConditionModel(3, "Value", "4.5/5", R.drawable.ic_condition_icon)
        )

        conditionAdapter = ConditionAdapter(ratingList)

        binding.ratingTypeRV.apply {
            layoutManager = GridLayoutManager(this@BuyersPropertyRatingActivity, 3)
            adapter = conditionAdapter

            isNestedScrollingEnabled = false
        }
    }
}
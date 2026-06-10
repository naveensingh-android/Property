package com.app.property.ui.activities.buyerFlow.propertiesComparison

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.SaveComparisonAdapter
import com.app.property.dataModel.SaveComparisonModel
import com.app.property.databinding.ActivitySaveComparisonBinding



class SaveComparisonActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySaveComparisonBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySaveComparisonBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        // Sample Data - replace with your actual data source
        val dataList = listOf(
            SaveComparisonModel(
                "1",
                "Luxury Penthouse",
                "Manhattan, New York",
                R.drawable.ic_luxury_penthouse
            ),
            SaveComparisonModel("2", "4 Bedroom Duplex", "Newark, New York", R.drawable.ic_luxury_penthouse),
            SaveComparisonModel("3", "Studio Apartment", "Queens, New York", R.drawable.ic_luxury_penthouse)
        )

        val adapter = SaveComparisonAdapter(dataList) { itemToDelete ->
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }
}
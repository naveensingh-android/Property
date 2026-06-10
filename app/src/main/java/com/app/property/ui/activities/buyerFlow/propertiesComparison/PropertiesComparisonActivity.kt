package com.app.property.ui.activities.buyerFlow.propertiesComparison

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.buyerFlowAdapter.PropertyComparisonAdapter
import com.app.property.dataModel.PropertyComparison
import com.app.property.databinding.ActivityPropertiesComparisonBinding
import com.app.property.ui.activities.buyerFlow.PropertiesComparisonFullViewActivity

class PropertiesComparisonActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPropertiesComparisonBinding
    private lateinit var adapter: PropertyComparisonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPropertiesComparisonBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupClicks()
        setupRecyclerView()

    }

    private fun setupClicks() {

        binding.backIV.setOnClickListener {
            finish()
        }

        binding.doneTV.setOnClickListener {
            val intent = Intent(this@PropertiesComparisonActivity,
                PropertiesComparisonFullViewActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupRecyclerView() {

        val propertyList = mutableListOf(
            PropertyComparison(1, 0, "$680K - $750K", "The Brooklyn Arc", "12000 sq. ft", "Brooklyn, New York"),
            PropertyComparison(2, 0, "$895K - $1.3M", "Central Edge Tower", "32000 sq. ft", "Midtown, New York")
        )

        adapter = PropertyComparisonAdapter(propertyList) { selectedProperty ->
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }
}
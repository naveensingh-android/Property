package com.app.property.ui.activities.buyerFlow.topAgents

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.ProfessionalAdapter
import com.app.property.dataModel.Professional
import com.app.property.databinding.ActivityBuyersWorkBinding
import com.app.property.ui.activities.vendorFlow.VendorsProfileActivity

class NearVendorsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuyersWorkBinding
    private lateinit var adapter: ProfessionalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize View Binding
        binding = ActivityBuyersWorkBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        setupRecyclerView()
        setClicks()
    }
    private fun setClicks(){
        binding.backIV.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        val items = listOf(
            Professional(R.drawable.electrical_images, "4.5", "UrbanFix Masters", "David Williams"),
            Professional(
                R.drawable.electrical_images,
                "5.0",
                "BrightSpark Electricians",
                "John Miller"
            ),
            Professional(
                R.drawable.electrical_images,
                "4.0",
                "Prime Home Solutions",
                "Lucas Geras"
            ),
            Professional(
                R.drawable.electrical_images,
                "4.8",
                "BrightLight Electric Co.",
                "Daniel Harris"
            )
        )

        adapter = ProfessionalAdapter(items){selectedProfessional ->
            val intent = Intent(this@NearVendorsActivity , VendorsProfileActivity::class.java)
            startActivity(intent)
        }

        binding.workRV.layoutManager = LinearLayoutManager(this)
        binding.workRV.adapter = adapter
    }
}
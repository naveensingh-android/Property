package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.ui.activities.YourListedPropertiesViewActivity
import com.app.property.adapter.agentFlowAdapter.NearByPropertyAdapter
import com.app.property.databinding.ActivityNearbyPropertiesListBinding
import com.app.property.utils.setSafeOnClickListener

class NearbyPropertiesListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNearbyPropertiesListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityNearbyPropertiesListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setUpClicks()
        setupRecyclerView()
    }

    private fun setUpClicks()= with(binding) {
        mapCL.setSafeOnClickListener {
            val intent = Intent(
                this@NearbyPropertiesListActivity,
                NearbyPropertiesMapViewActivity::class.java
            )
            startActivity(intent)

        }

        backIV.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {

        val adapter = NearByPropertyAdapter { position ->

            // ✅ Open next Activity on item click
            val intent = Intent(
                this@NearbyPropertiesListActivity,
                YourListedPropertiesDetailActivity::class.java
            )

            // Optional: pass data
            intent.putExtra("property_position", position)

            startActivity(intent)
        }

        binding.nearByPropertyRV.apply {
            layoutManager = LinearLayoutManager(this@NearbyPropertiesListActivity)
            this.adapter = adapter
            setHasFixedSize(true)
        }
    }
}
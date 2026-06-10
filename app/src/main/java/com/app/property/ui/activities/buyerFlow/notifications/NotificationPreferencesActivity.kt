package com.app.property.ui.activities.buyerFlow.notifications

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.PreferencesAdapter
import com.app.property.dataModel.PreferenceModel
import com.app.property.databinding.ActivityBuyersFilterBinding
import com.app.property.databinding.ActivityNotificationPreferencesBinding

class NotificationPreferencesActivity : AppCompatActivity() {

    private val binding: ActivityNotificationPreferencesBinding by lazy {
        ActivityNotificationPreferencesBinding.inflate(layoutInflater)
    }

    private lateinit var adapter: PreferencesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecyclerView()
        setClicks()
    }
    private  fun setClicks() {
        binding.backIV.setOnClickListener {
            finish()
        }
    }
    private fun setupRecyclerView() {
        val prefList = listOf(
            PreferenceModel(1, "Price Drop Alerts", true),
            PreferenceModel(2, "Status Change Alerts", false),
            PreferenceModel(3, "New property Listing", true)
        )

        adapter = PreferencesAdapter(prefList) { model, isChecked ->
        }

        binding.notificationPreferencesRV.adapter = adapter
    }
}
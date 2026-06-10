package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.NotificationsAdapter
import com.app.property.dataModel.NotificationItem
import com.app.property.databinding.ActivityNotificationsBinding

class NotificationsActivity : AppCompatActivity() {

    private val binding: ActivityNotificationsBinding by lazy {
        ActivityNotificationsBinding.inflate(layoutInflater)
    }

    private val mAdapter by lazy { NotificationsAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupUI()
        setupClicks()
    }

    private fun setupUI() = with(binding) {
        notificationsRV.layoutManager = LinearLayoutManager(this@NotificationsActivity)
        notificationsRV.adapter = mAdapter

        val data = listOf(
            NotificationItem(
                1,
                "Request Search Access",
                "Jules Boutin shared a property...",
                "2 min ago",
                true
            ),
            NotificationItem(2, "Price Drop Alert", "The price for 'Luxury Penthouse'...", "1 hour ago", false),
            NotificationItem(3, "New Property Listed", "A new 2 BHK apartment...", "1 day ago", false)
        )

        mAdapter.submitList(data)
    }
    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
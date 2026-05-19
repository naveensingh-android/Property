package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.NotificationsAdapter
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
        notificationsRV.apply {
            layoutManager = LinearLayoutManager(this@NotificationsActivity)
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
package com.app.property.ui.activities

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.AcceptedRequestsAdapter
import com.app.property.adapter.agentFlowAdapter.PendingRequestsAdapter
import com.app.property.databinding.ActivityPendingTourRequestsBinding


class PendingTourRequestsActivity : AppCompatActivity() {

    private val binding: ActivityPendingTourRequestsBinding by lazy {
        ActivityPendingTourRequestsBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerViews()
        setupUI()
        setupClicks()
    }

    private fun setupRecyclerViews() = with(binding) {
        // Setup Pending RV
        pendingRV.layoutManager = LinearLayoutManager(this@PendingTourRequestsActivity)
        pendingRV.adapter = PendingRequestsAdapter()

        // Setup Accepted RV
        acceptedRV.layoutManager = LinearLayoutManager(this@PendingTourRequestsActivity)
        acceptedRV.adapter = AcceptedRequestsAdapter()
    }

    private fun setupUI() {
        selectPendingTab()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener { finish() }

        pendingTV.setOnClickListener { selectPendingTab() }
        acceptedTV.setOnClickListener { selectAcceptedTab() }
    }

    private fun selectPendingTab() = with(binding) {
        pendingTV.setBackgroundResource(R.drawable.tab_selected)
        acceptedTV.setBackgroundResource(R.drawable.unselected_tab)
        pendingTV.setTextColor(ContextCompat.getColor(this@PendingTourRequestsActivity, R.color.white))
        acceptedTV.setTextColor(ContextCompat.getColor(this@PendingTourRequestsActivity, R.color.black))

        pendingRV.visibility = View.VISIBLE
        acceptedRV.visibility = View.GONE
    }

    private fun selectAcceptedTab() = with(binding) {
        acceptedTV.setBackgroundResource(R.drawable.tab_selected)
        pendingTV.setBackgroundResource(R.drawable.unselected_tab)
        acceptedTV.setTextColor(ContextCompat.getColor(this@PendingTourRequestsActivity, R.color.white))
        pendingTV.setTextColor(ContextCompat.getColor(this@PendingTourRequestsActivity, R.color.black))

        acceptedRV.visibility = View.VISIBLE
        pendingRV.visibility = View.GONE
    }
}
package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.adapter.buyerFlowAdapter.SetReminderAdapter
import com.app.property.databinding.ActivityAddHomeMaintenancePlannerBinding
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager

class AddHomeMaintenancePlannerActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityAddHomeMaintenancePlannerBinding.inflate(layoutInflater)
    }

    private lateinit var reminderAdapter: SetReminderAdapter
    private var selectedReminderFrequency: String = "Hour"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() {
        reminderAdapter = SetReminderAdapter { frequency ->
            selectedReminderFrequency = frequency
        }

        val flexboxLayoutManager = FlexboxLayoutManager(this).apply {
            flexDirection = FlexDirection.ROW
            flexWrap = FlexWrap.WRAP
        }

        binding.setReminderRV.apply {
            layoutManager = flexboxLayoutManager
            adapter = reminderAdapter
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        timePickerCL.setOnClickListener {
        }

        submitTV.setOnClickListener {
            val title = titleET.text.toString().trim()
            val description = descriptionET.text.toString().trim()

            if (title.isEmpty()) {
                return@setOnClickListener
            }

            Toast.makeText(
                this@AddHomeMaintenancePlannerActivity,
                "Submitted! Frequency: $selectedReminderFrequency",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
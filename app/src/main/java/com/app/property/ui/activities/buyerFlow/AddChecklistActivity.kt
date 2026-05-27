package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.AddedChecklistAdapter
import com.app.property.databinding.ActivityAddChecklistBinding

class AddChecklistActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityAddChecklistBinding.inflate(layoutInflater)
    }

    private lateinit var addedChecklistAdapter: AddedChecklistAdapter
    private val checklistItemsList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        addMoreTV.setOnClickListener {
            val currentItemName = checklistNameET.text.toString().trim()
            if (currentItemName.isNotEmpty()) {
                checklistItemsList.add(currentItemName)

                addedChecklistAdapter.submitList(checklistItemsList.toList())

                checklistNameET.text?.clear()
            } else {
            }
        }
        saveTV.setOnClickListener {
        }
    }

    private fun setupRecyclerView() {
        addedChecklistAdapter = AddedChecklistAdapter { position ->
            if (position in checklistItemsList.indices) {
                checklistItemsList.removeAt(position)
                addedChecklistAdapter.submitList(checklistItemsList.toList())
            }
        }

        binding.addedItemsRV.apply {
            layoutManager = LinearLayoutManager(this@AddChecklistActivity)
            adapter = addedChecklistAdapter
        }
    }
}
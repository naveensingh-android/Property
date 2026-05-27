package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.databinding.ActivityChecklistBinding

class ChecklistActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityChecklistBinding.inflate(layoutInflater)
    }

    private lateinit var checkListAdapter: CheckListAdapter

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
    }

    private fun setupRecyclerView() {
        checkListAdapter = CheckListAdapter { position ->
            Toast.makeText(this, "Clicked checklist item index: $position", Toast.LENGTH_SHORT).show()
        }

        binding.checkListRV.apply {
            layoutManager = LinearLayoutManager(this@ChecklistActivity)
            adapter = checkListAdapter
        }

        checkListAdapter.submitList((0..3).toList())
    }
}
package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.UserAdapter
import com.app.property.dataModel.UserModel
import com.app.property.databinding.ActivityRequestAccessBinding

class RequestAccessActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRequestAccessBinding
    // Change to MutableList so we can modify the selection state
    private val userList = mutableListOf(
        UserModel(1, "Ben Parker", R.drawable.dummy_profile),
        UserModel(2, "Brooke Taylor", R.drawable.dummy_profile, false),
        UserModel(3, "Ava Lopez", R.drawable.dummy_profile, false)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRequestAccessBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        setClicks()

        val adapter = UserAdapter(userList) { position ->
            val previouslySelected = userList.indexOfFirst { it.isSelected }

            if (previouslySelected != -1) {
                userList[previouslySelected].isSelected = false
                binding.recyclerView.adapter?.notifyItemChanged(previouslySelected)
            }

            // Select the new one
            userList[position].isSelected = true
            binding.recyclerView.adapter?.notifyItemChanged(position)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }
    private fun setClicks(){
        binding.backIV.setOnClickListener {
            finish()
        }
    }
    }

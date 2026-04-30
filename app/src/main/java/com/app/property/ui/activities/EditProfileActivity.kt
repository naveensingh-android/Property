package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.dataModel.SelectSpecialtyModel
import com.app.property.adapter.agentFlowAdapter.SelectSpecialtyAdapter
import com.app.property.databinding.ActivityEditProfileBinding
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent

class EditProfileActivity : AppCompatActivity() {

    private val binding: ActivityEditProfileBinding by lazy {
        ActivityEditProfileBinding.inflate(layoutInflater)
    }

    private lateinit var adapter: SelectSpecialtyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecyclerView()
        setUpClicks()
    }

    private fun setUpClicks() = with(binding){
        saveTV.setOnClickListener {
            finish()
        }

        backIV.setOnClickListener {
            finish()
        }

    }

    private fun setupRecyclerView() {
        adapter = SelectSpecialtyAdapter { selectedItem ->
        }

        val flexboxLayoutManager = FlexboxLayoutManager(this).apply {
            flexDirection = FlexDirection.ROW
            flexWrap = FlexWrap.WRAP
            justifyContent = JustifyContent.FLEX_START
        }

        binding.specialtyRV.layoutManager = flexboxLayoutManager
        binding.specialtyRV.adapter = adapter

        val specialties = listOf(
            SelectSpecialtyModel(1, "Sales"),
            SelectSpecialtyModel(2, "Rental"),
            SelectSpecialtyModel(3, "New Development"),
            SelectSpecialtyModel(4, "All")
        )

        adapter.submitList(specialties)
    }
}

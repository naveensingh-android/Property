package com.app.property.ui.activities.basicAuth

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.adapter.agentFlowAdapter.SelectSpecialtyAdapter
import com.app.property.dataModel.SelectSpecialtyModel
import com.app.property.databinding.ActivitySignUpProfessionalInfoBinding
import com.app.property.ui.activities.SignUpSubscriptionPlanActivity
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent

class SignUpProfessionalInfoActivity : AppCompatActivity() {

    private val binding: ActivitySignUpProfessionalInfoBinding by lazy {
        ActivitySignUpProfessionalInfoBinding.inflate(layoutInflater)
    }

    private lateinit var adapter: SelectSpecialtyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setUpClicks()
        setupRecyclerView()
    }

    private fun setUpClicks() = with(binding){
        backIV.setOnClickListener {
            finish()
        }

        continueTV.setOnClickListener {
            val intent = Intent(
                this@SignUpProfessionalInfoActivity,
                SignUpSubscriptionPlanActivity::class.java
            )
            startActivity(intent)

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

        binding.selectSpecialtyRV.layoutManager = flexboxLayoutManager
        binding.selectSpecialtyRV.adapter = adapter

        val specialties = listOf(
            SelectSpecialtyModel(1, "Sales"),
            SelectSpecialtyModel(2, "Rental"),
            SelectSpecialtyModel(3, "New Development"),
            SelectSpecialtyModel(4, "All")
        )
        adapter.submitList(specialties)
    }
}
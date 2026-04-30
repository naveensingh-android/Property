package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityMortageCalculateBinding
import com.app.property.utils.setSafeOnClickListener

class MortageCalculateActivity : AppCompatActivity() {

    private val binding: ActivityMortageCalculateBinding by lazy {
        ActivityMortageCalculateBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupKeyboardScroll()
        setupClicks()
    }

    private fun setupKeyboardScroll() = with(binding) {

        val editTexts = listOf(
            propertyPriceET,
            downPaymentET,
            loanAmountET,
            interestRateET,
            loanTenureET,
            propertyTaxET,
            insuranceET,
            hoaFeesET
        )

        editTexts.forEach { editText ->
            editText.setOnFocusChangeListener { view, hasFocus ->
                if (hasFocus) {
                    scrollView.post {
                        scrollView.smoothScrollTo(0, view.bottom)
                    }
                }
            }
        }
    }

    private fun setupClicks() =with(binding){

        calculateTV.setSafeOnClickListener {
            val intent =
                Intent(this@MortageCalculateActivity, PropertyTourRequestActivity::class.java)
            startActivity(intent)
        }

        backIV.setOnClickListener {
            finish()
        }

    }
}
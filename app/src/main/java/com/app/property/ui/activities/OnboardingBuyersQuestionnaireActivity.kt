package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.app.property.R
import com.app.property.databinding.ActivityOnboardingBuyersQuestionnaireBinding
import com.app.property.ui.activities.buyerFlow.ReadyActivity
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep10Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep11Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep1Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep2Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep3Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep4Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep5Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep6Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep7Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep8Fragment
import com.app.property.ui.fragment.buyersOnBoarding.BuyersOnBoardingStep9Fragment

class OnboardingBuyersQuestionnaireActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBuyersQuestionnaireBinding
    private var currentStep = 0

    private val fragments: List<Fragment> by lazy {
        listOf(
            BuyersOnBoardingStep1Fragment(),
            BuyersOnBoardingStep2Fragment(),
            BuyersOnBoardingStep3Fragment(),
            BuyersOnBoardingStep4Fragment(),
            BuyersOnBoardingStep5Fragment(),
            BuyersOnBoardingStep6Fragment(),
            BuyersOnBoardingStep7Fragment(),
            BuyersOnBoardingStep8Fragment(),
            BuyersOnBoardingStep9Fragment(),
            BuyersOnBoardingStep10Fragment(),
            BuyersOnBoardingStep11Fragment(),

            )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOnboardingBuyersQuestionnaireBinding.inflate(layoutInflater)
        setContentView(binding.root)
        loadFragment(0)
        binding.backIV.setOnClickListener {
            goToPreviousStep()
        }

    }

    fun goToNextStep() {
        if (currentStep < fragments.lastIndex) {
            currentStep++
            loadFragment(currentStep)
        } else {
            val intent = Intent(this, ReadyActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    fun goToPreviousStep() {
        if (currentStep > 0) {
            currentStep--
            loadFragment(currentStep)
        } else {
            finish()
        }
    }

    private fun loadFragment(step: Int) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.onboardingFragmentContainer, fragments[step])
            .commit()
        updateIndicator(step)
    }

    private fun updateIndicator(step: Int) {
        for (i in 0 until binding.indicatorLayout.childCount) {
            val view = binding.indicatorLayout.getChildAt(i)

            val isActive = i <= step

            view.setBackgroundResource(
                if (isActive)
                    R.drawable.bg_indicator_active
                else
                    R.drawable.bg_indicator_inactive
            )
        }
    }
}
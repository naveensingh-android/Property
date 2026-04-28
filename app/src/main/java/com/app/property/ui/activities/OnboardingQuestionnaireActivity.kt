package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.app.property.R
import com.app.property.databinding.ActivityOnboardingQuestionnaireBinding
import com.app.property.ui.fragment.buyerFlow.BuyersHomeFragment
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
import com.app.property.ui.fragment.onboarding.OnboardingStep1Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep2Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep3Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep4Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep5Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep6Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep7Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep8Fragment
import com.app.property.ui.fragment.onboarding.OnboardingStep9Fragment

class OnboardingQuestionnaireActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingQuestionnaireBinding
    private var currentStep = 0

    private val fragments: List<Fragment> by lazy {
        listOf(
            BuyersHomeFragment()
//            OnboardingStep1Fragment(),
//            OnboardingStep2Fragment(),
//            OnboardingStep3Fragment(),
//            OnboardingStep4Fragment(),
//            OnboardingStep5Fragment(),
//            OnboardingStep6Fragment(),
//            OnboardingStep7Fragment(),
//            OnboardingStep8Fragment(),
//            OnboardingStep9Fragment()
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOnboardingQuestionnaireBinding.inflate(layoutInflater)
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
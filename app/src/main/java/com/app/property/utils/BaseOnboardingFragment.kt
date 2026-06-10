package com.app.property.utils

import androidx.fragment.app.Fragment
import com.app.property.ui.activities.OnboardingBuyersQuestionnaireActivity
import com.app.property.ui.activities.OnboardingQuestionnaireActivity

open class BaseOnboardingFragment : Fragment() {

    fun next() {
        when (val act = activity) {
            is OnboardingQuestionnaireActivity -> act.goToNextStep()
            is OnboardingBuyersQuestionnaireActivity -> act.goToNextStep()
        }
    }

    fun back() {
        when (val act = activity) {
            is OnboardingQuestionnaireActivity -> act.goToPreviousStep()
            is OnboardingBuyersQuestionnaireActivity -> act.goToPreviousStep()
        }
    }
}
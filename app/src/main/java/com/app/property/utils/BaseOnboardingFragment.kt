package com.app.property.utils

import androidx.fragment.app.Fragment
import com.app.property.ui.activities.OnboardingQuestionnaireActivity

open class BaseOnboardingFragment : Fragment() {

    fun next() {
        (activity as? OnboardingQuestionnaireActivity)?.goToNextStep()
    }

    fun back() {
        (activity as? OnboardingQuestionnaireActivity)?.goToPreviousStep()
    }
}

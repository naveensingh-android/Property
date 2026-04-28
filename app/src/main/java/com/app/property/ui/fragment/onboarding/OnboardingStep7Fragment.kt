package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.property.databinding.FragmentOnboardingStep7Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep7Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep7Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep7Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClicks()
    }


    private fun setupClicks() = with(binding) {


        nextTV.setOnClickListener {
            next()
        }


        skipTV.setOnClickListener {
            val intent = Intent(requireContext(), AgentFlowBottomNavActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Prevent memory leaks
    }
}
package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.AiToolOption
import com.app.property.adapter.agentFlowAdapter.ComfortableAiToolsAdapter
import com.app.property.databinding.FragmentOnboardingStep5Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep5Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep5Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ComfortableAiToolsAdapter
    private var aiOptions = listOf<AiToolOption>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep5Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClicks()
        loadInitialData()
    }

    private fun setupRecyclerView() = with(binding) {
        adapter = ComfortableAiToolsAdapter { clickedItem ->
            val updatedList = adapter.currentList.map {
                if (it.id == clickedItem.id) {
                    it.copy(isSelected = !it.isSelected)
                } else {
                    it
                }
            }
            adapter.submitList(updatedList)
        }

        comfortableAiToolsRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = this@OnboardingStep5Fragment.adapter
        }
    }

    private fun loadInitialData() {
        aiOptions = listOf(
            AiToolOption(1, "Yes"),
            AiToolOption(2, "Somewhat"),
            AiToolOption(3, "Need help getting started")
        )
        adapter.submitList(aiOptions)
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
        _binding = null
    }
}
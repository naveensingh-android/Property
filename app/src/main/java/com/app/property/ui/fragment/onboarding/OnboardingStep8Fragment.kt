package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.SpecializeFollowingAdapter
import com.app.property.adapter.agentFlowAdapter.SpecializeOption
import com.app.property.databinding.FragmentOnboardingStep8Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep8Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep8Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: SpecializeFollowingAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep8Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClicks()
        loadInitialData()
    }

    private fun setupRecyclerView() = with(binding) {
        adapter = SpecializeFollowingAdapter { clickedItem ->
            // Update the list by toggling the selection of the clicked item
            val updatedList = adapter.currentList.map {
                if (it.id == clickedItem.id) {
                    it.copy(isSelected = !it.isSelected)
                } else {
                    it
                }
            }
            adapter.submitList(updatedList)
        }

        specializeFollowingRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = this@OnboardingStep8Fragment.adapter
        }
    }

    private fun loadInitialData() {
        val options = listOf(
            SpecializeOption(1, "Relocations"),
            SpecializeOption(2, "New construction"),
            SpecializeOption(3, "Foreclosures"),
            SpecializeOption(4, "FSBO support"),
            SpecializeOption(5, "Airbnb insights"),
            SpecializeOption(6, "Other")
        )
        adapter.submitList(options)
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
package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.SoloTeamAdapter
import com.app.property.adapter.agentFlowAdapter.SoloTeamOption
import com.app.property.databinding.FragmentOnboardingStep6Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep6Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep6Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: SoloTeamAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep6Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClicks()
        loadInitialData()
    }

    private fun setupRecyclerView() = with(binding) {
        adapter = SoloTeamAdapter { clickedItem ->
            val updatedList = adapter.currentList.map {
                if (it.id == clickedItem.id) {
                    it.copy(isSelected = !it.isSelected)
                } else {
                    it
                }
            }
            adapter.submitList(updatedList)
        }

        soloTeamRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = this@OnboardingStep6Fragment.adapter
        }
    }

    private fun loadInitialData() {
        val options = listOf(
            SoloTeamOption(1, "Solo"),
            SoloTeamOption(2, "Small team"),
            SoloTeamOption(3, "Big brokerage team")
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
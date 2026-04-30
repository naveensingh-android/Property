package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.property.adapter.agentFlowAdapter.PreferNewClientAdapter
import com.app.property.dataModel.PreferNewClientModel
import com.app.property.databinding.FragmentOnboardingStep4Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep4Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep4Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: PreferNewClientAdapter
    private var items = listOf<PreferNewClientModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep4Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClicks()
        loadInitialData()
    }

    private fun setupRecyclerView() = with(binding) {
        adapter = PreferNewClientAdapter { selectedItem ->
            // Use adapter.currentList to ensure we are mapping against the most recent state
            val updatedList = adapter.currentList.map {
                if (it.id == selectedItem.id) {
                    it.copy(isSelected = !it.isSelected)
                } else {
                    it
                }
            }
            adapter.submitList(updatedList)
        }
        preferNewClientRV.adapter = adapter
    }

    private fun loadInitialData() {
        items = listOf(
            PreferNewClientModel(1, "Phone"),
            PreferNewClientModel(2, "Text"),
            PreferNewClientModel(3, "Zoom"),
            PreferNewClientModel(4, "In person")
        )
        adapter.submitList(items)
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
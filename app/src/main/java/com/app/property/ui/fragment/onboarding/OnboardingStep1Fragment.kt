package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.ClientThriveAdapter
import com.app.property.dataModel.ClientThriveModel
import com.app.property.databinding.FragmentOnboardingStep1Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep1Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep1Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ClientThriveAdapter
    private var currentList = mutableListOf<ClientThriveModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClicks()
        loadData()
    }

    private fun setupRecyclerView() = with(binding) {
        adapter = ClientThriveAdapter { clickedItem ->
            updateSelection(clickedItem)
        }
        clientThriveRV.layoutManager = LinearLayoutManager(requireContext())
        clientThriveRV.adapter = adapter
    }

    private fun loadData() {
        currentList = mutableListOf(
            ClientThriveModel(1, "First-time buyers"),
            ClientThriveModel(2, "Seller's agent"),
            ClientThriveModel(3, "Investors"),
            ClientThriveModel(4, "Luxury clients"),
            ClientThriveModel(5, "FSBO conversions"),
        )
        adapter.submitList(currentList)
    }

    private fun updateSelection(selectedItem: ClientThriveModel) {
        // Map creates new object copies, which DiffUtil needs to detect changes
        val updatedList = adapter.currentList.map {
            if (it.id == selectedItem.id) {
                it.copy(isSelected = !it.isSelected)
            } else {
                it
            }
        }

        // Submit the new list to the adapter
        adapter.submitList(updatedList)
    }

    private fun setupClicks() = with(binding) {
        nextTV.setOnClickListener { next() }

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
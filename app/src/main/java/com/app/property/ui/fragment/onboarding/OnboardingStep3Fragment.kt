package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.property.adapter.DescribeCommunicationAdapter
import com.app.property.dataModel.DescribeCommunicationModel
import com.app.property.databinding.FragmentOnboardingStep3Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep3Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep3Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: DescribeCommunicationAdapter
    private var items = listOf<DescribeCommunicationModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClicks()
        loadInitialData()
    }

    private fun setupRecyclerView() = with(binding) {
        adapter = DescribeCommunicationAdapter { selectedItem ->
            // Use adapter.currentList to ensure we have the latest state
            val updatedList = adapter.currentList.map {
                if (it.id == selectedItem.id) {
                    it.copy(isSelected = !it.isSelected)
                } else {
                    it
                }
            }
            adapter.submitList(updatedList)
        }
        describeCommunicationRV.adapter = adapter
    }

    private fun loadInitialData() {
        items = listOf(
            DescribeCommunicationModel(1, "Direct & fast"),
            DescribeCommunicationModel(2, "Warm & friendly"),
            DescribeCommunicationModel(3, "Detail-oriented"),
            DescribeCommunicationModel(4, "Laid-back")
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
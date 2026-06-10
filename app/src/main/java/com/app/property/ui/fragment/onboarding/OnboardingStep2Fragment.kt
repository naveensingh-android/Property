package com.app.property.ui.fragment.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.FavoritesNeighborhoodAdapter
import com.app.property.dataModel.FavoritesNeighborhoodModel
import com.app.property.databinding.FragmentOnboardingStep2Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment

class OnboardingStep2Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentOnboardingStep2Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: FavoritesNeighborhoodAdapter
    private var neighborhoodList = mutableListOf<FavoritesNeighborhoodModel>()
    private var idCounter = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingStep2Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupClicks()
        // ❌ Removed addInitialItem() so the list starts completely empty.
    }

    private fun setupRecyclerView() = with(binding) {
        adapter = FavoritesNeighborhoodAdapter(
            onRemoveClick = { item -> removeItem(item) },
            onNameChanged = { position, newName ->
                if (position != -1 && position < neighborhoodList.size) {
                    // Create a new instance copy to ensure DiffUtil detects content changes perfectly
                    neighborhoodList[position] = neighborhoodList[position].copy(name = newName)
                }
            }
        )

        favoritesNeighborhoodRV.layoutManager = LinearLayoutManager(requireContext())
        favoritesNeighborhoodRV.adapter = adapter
    }

    private fun setupClicks() = with(binding) {
        addMoreTV.setOnClickListener {
            addNewItem()
        }

        nextTV.setOnClickListener {
            next()
        }

        skipTV.setOnClickListener {
            val intent = Intent(requireContext(), AgentFlowBottomNavActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
    }

    private fun addNewItem() {
        neighborhoodList.add(
            FavoritesNeighborhoodModel(id = idCounter++)
        )
        adapter.submitList(neighborhoodList.toList())
    }

    private fun removeItem(item: FavoritesNeighborhoodModel) {
        neighborhoodList.remove(item)
        adapter.submitList(neighborhoodList.toList())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
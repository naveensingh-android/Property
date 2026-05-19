package com.app.property.ui.fragment.bottomTabs

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.ui.activities.FilterActivity
import com.app.property.adapter.agentFlowAdapter.ComingSoonPropertyAdapter
import com.app.property.adapter.agentFlowAdapter.PropertyAdapter
import com.app.property.databinding.FragmentHomeBinding
import com.app.property.ui.activities.AgentListingActivity
import com.app.property.ui.activities.ComingSoonPropertiesActivity
import com.app.property.ui.activities.ComingSoonPropertyDetailActivity
import com.app.property.ui.activities.NearbyPropertiesMapViewActivity
import com.app.property.ui.activities.NotificationsActivity
import com.app.property.ui.activities.SelectYourLocationActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.vendorFlow.SearchScreenActivity
import com.app.property.utils.setSafeOnClickListener

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    //    private lateinit var listedPropertyAdapter: ListedPropertiedAdapter
    private lateinit var comingSoonAdapter: ComingSoonPropertyAdapter
    private lateinit var propertyAdapter: PropertyAdapter


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupComingSoonRV()
        setupPropertyRV()
        setupClicks()
    }

    private fun setupComingSoonRV() {

        comingSoonAdapter = ComingSoonPropertyAdapter { item ->

            val intent = Intent(requireContext(), ComingSoonPropertyDetailActivity::class.java)
            startActivity(intent)
        }

        binding.comingSoonPropertyRV.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = comingSoonAdapter
            clipToPadding = false
            clipChildren = false
        }

        comingSoonAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupPropertyRV() {
        propertyAdapter = PropertyAdapter()
        binding.propertyRV.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = propertyAdapter

            clipToPadding = false
            clipChildren = false
        }
        propertyAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {
        searchLocationET.setSafeOnClickListener {
            val intent = Intent(requireContext(), SearchScreenActivity::class.java)
            startActivity(intent)
        }

        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }

        filterIV.setSafeOnClickListener {
            val intent = Intent(requireContext(), FilterActivity::class.java)
            startActivity(intent)
        }

        notificationIV.setSafeOnClickListener {
            val intent = Intent(requireContext(), NotificationsActivity::class.java)
            startActivity(intent)
        }

        locationNameTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), SelectYourLocationActivity::class.java)
            startActivity(intent)
        }

        mapIV.setSafeOnClickListener {
            val intent = Intent(requireContext() , NearbyPropertiesMapViewActivity::class.java)
            startActivity(intent)
        }

        comingSoonPropertiesViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext() , ComingSoonPropertiesActivity::class.java)
            startActivity(intent)
        }

        newLeadsViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext() , AgentListingActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
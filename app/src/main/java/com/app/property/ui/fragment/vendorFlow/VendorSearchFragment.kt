package com.app.property.ui.fragment.vendorFlow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.ComingSoonPropertyAdapter
import com.app.property.databinding.FragmentVendorSearchBinding
import com.app.property.ui.activities.ComingSoonPropertiesActivity
import com.app.property.ui.activities.ComingSoonPropertyDetailActivity
import com.app.property.ui.activities.vendorFlow.SearchScreenActivity
import com.app.property.utils.setSafeOnClickListener

class VendorSearchFragment : Fragment() {

    private var _binding: FragmentVendorSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var comingSoonAdapter: ComingSoonPropertyAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVendorSearchBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClicks()
        setupComingSoonRV()
    }
    private fun setupClicks() =with(binding) {

        comingSoonPropertiesViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), ComingSoonPropertiesActivity::class.java)
            startActivity(intent)
        }

        searchLocationTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), SearchScreenActivity::class.java)
            startActivity(intent)
        }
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
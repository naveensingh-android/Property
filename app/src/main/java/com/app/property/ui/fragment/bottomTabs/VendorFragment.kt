package com.app.property.ui.fragment.bottomTabs

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.VendorRequestsAdapter
import com.app.property.databinding.FragmentVendorBinding
import android.content.Intent
import com.app.property.ui.activities.YourListedPropertiesViewActivity
import com.app.property.ui.activities.VendorDetailActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.utils.setSafeOnClickListener

class VendorFragment : Fragment(R.layout.fragment_vendor) {

    private var _binding: FragmentVendorBinding? = null
    private val binding get() = _binding!!

    private val vendorAdapter by lazy {
        VendorRequestsAdapter { clickedItem ->
            // This is triggered ONLY when clicking the entire item layout (except sub-buttons)
            val intent = Intent(requireContext(), VendorDetailActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentVendorBinding.bind(view)
        setupRecyclerView()
        setupClicks()
        selectTab(0)
    }

    private fun setupRecyclerView() {
        binding.vendorRequestsRV.adapter = vendorAdapter
    }

    private fun setupClicks() = with(binding) {
        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }

        addButtonIV.setSafeOnClickListener {
            val intent = Intent(requireContext(), YourListedPropertiesViewActivity::class.java)
            startActivity(intent)
        }

        sentRequestTab.setOnClickListener { selectTab(0) }
        activeTab.setOnClickListener { selectTab(1) }
        closedTab.setOnClickListener { selectTab(2) }
    }

    private fun selectTab(position: Int) = with(binding) {
        val activeColor = ContextCompat.getColor(requireContext(), R.color.light_sky_color)
        val inactiveColor = ContextCompat.getColor(requireContext(), R.color.grey1)

        sentRequestTab.setTextColor(if (position == 0) activeColor else inactiveColor)
        activeTab.setTextColor(if (position == 1) activeColor else inactiveColor)
        closedTab.setTextColor(if (position == 2) activeColor else inactiveColor)

        indicatorSent.visibility = if (position == 0) View.VISIBLE else View.INVISIBLE
        indicatorDead.visibility = if (position == 1) View.VISIBLE else View.INVISIBLE
        indicatorCompleted.visibility = if (position == 2) View.VISIBLE else View.INVISIBLE

        vendorAdapter.updateTab(position)
        updateRecyclerViewData()
    }

    private fun updateRecyclerViewData() {
        val dummyList = listOf(0, 1, 2, 3, 4, 5, 6, 7, 8)
        vendorAdapter.submitList(dummyList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
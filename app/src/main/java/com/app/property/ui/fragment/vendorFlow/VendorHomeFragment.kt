package com.app.property.ui.fragment.vendorFlow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.PropertyLocationAdapter
import com.app.property.databinding.BottomsheetSendQuotationBinding
import com.app.property.databinding.FragmentVendorHomeBinding
import com.app.property.ui.activities.NotificationsActivity
import com.app.property.ui.activities.SelectYourLocationActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.vendorFlow.VendorDetailscreenActivity
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showBottomSheetDialog1

class VendorHomeFragment : Fragment() {

    private var _binding: FragmentVendorHomeBinding? = null
    private val binding get() = _binding!!

    private val propertyAdapter by lazy {
        PropertyLocationAdapter(
            onItemClick = { propertyName ->
                val intent = Intent(requireContext(), VendorDetailscreenActivity::class.java)
                intent.putExtra("PROPERTY_NAME", propertyName)
                startActivity(intent)
            },
            onSendQuotationClick = { propertyName ->
                showQuotationBottomSheet(propertyName)
            }
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVendorHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClicks()
        updateTabs(binding.activeLeadsTV)
    }


    private fun showQuotationBottomSheet(propertyName: String) {
        showBottomSheetDialog1(
            requireContext(),
            BottomsheetSendQuotationBinding::inflate
        ) { sheetBinding, dialog ->

            // --- ADD THIS SECTION TO INCREASE BLUR/DIM ---
            dialog.window?.let { window ->
                // Ensure the dim flag is on
                window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND)
                // 0.7f - 0.8f provides that heavy "blurred" focus look
                window.setDimAmount(0.7f)
            }
            // --------------------------------------------

            sheetBinding.apply {
                cancelIV.setSafeOnClickListener {
                    dialog.dismiss()
                }

                submitTV.setSafeOnClickListener {
                    dialog.dismiss()
                }
            }
        }
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = propertyAdapter
        }

        val dummyData = listOf("4 BHK Duplex", "Luxury Penthouse", "Modern Studio", "Family Villa")
        propertyAdapter.submitList(dummyData)
    }

    private fun setupClicks() = with(binding) {
        newLeadsTV.setOnClickListener { updateTabs(newLeadsTV) }
        activeLeadsTV.setOnClickListener { updateTabs(activeLeadsTV) }
        completeSoldTV.setOnClickListener { updateTabs(completeSoldTV) }

        notificationIV.setSafeOnClickListener {
            startActivity(Intent(requireContext(), NotificationsActivity::class.java))
        }

        locationNameTV.setSafeOnClickListener {
            startActivity(Intent(requireContext(), SelectYourLocationActivity::class.java))
        }

        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }

    }

    private fun updateTabs(selectedTab: TextView) {
        val tabs = listOf(binding.newLeadsTV, binding.activeLeadsTV, binding.completeSoldTV)

        tabs.forEach { tab ->
            if (tab == selectedTab) {
                tab.setBackgroundResource(R.drawable.tab_selected)
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            } else {
                tab.setBackgroundResource(R.drawable.unselected_tab)
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
            }
        }

        when (selectedTab.id) {
            R.id.newLeadsTV -> propertyAdapter.setActionVisibility(true)
            R.id.activeLeadsTV, R.id.completeSoldTV -> propertyAdapter.setActionVisibility(false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
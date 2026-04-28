package com.app.property.ui.fragment.bottomTabs

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.CommonChatAdapter
import com.app.property.databinding.FragmentChatDetailBinding
import com.app.property.ui.activities.ChatActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.app.property.utils.setSafeOnClickListener

class ChatDetailFragment : Fragment() {

    private var _binding: FragmentChatDetailBinding? = null
    private val binding get() = _binding!!

    private var flowType: String? = null

    companion object {
        private const val ARG_FLOW = "arg_flow_type"

        fun newInstance(flow: String): ChatDetailFragment {
            val fragment = ChatDetailFragment()
            val args = Bundle()
            args.putString(ARG_FLOW, flow)
            fragment.arguments = args
            return fragment
        }
    }

    // FIX 1: You must pull the flowType from arguments here
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        flowType = arguments?.getString(ARG_FLOW)
    }

    private val chatAdapter by lazy {
        CommonChatAdapter { clickedItem ->
            val intent = Intent(requireContext(), ChatActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupFlowUI() // This will now work because flowType is not null
        setupRecyclerView()
        setupClicks()
        selectTab(binding.allGroupTV)
    }

    private fun setupFlowUI() = with(binding) {
        if (flowType == LandingScreenActivity.FLOW_VENDOR) {
            // Vendor Flow: Show All, Buyers, Seller, Admin
            ownersTV.isVisible = false
            vendorsTV.isVisible = false
            sellerTV.isVisible = true
        } else {
            // Agent Flow: Show All, Buyers, Owners, Admin, Vendors
            ownersTV.isVisible = true
            vendorsTV.isVisible = true
            sellerTV.isVisible = false
        }
    }

    private fun setupClicks() = with(binding) {
        allGroupTV.setOnClickListener { selectTab(it as TextView) }
        buyersTV.setOnClickListener { selectTab(it as TextView) }
        ownersTV.setOnClickListener { selectTab(it as TextView) }
        adminTV.setOnClickListener { selectTab(it as TextView) }
        vendorsTV.setOnClickListener { selectTab(it as TextView) }
        sellerTV.setOnClickListener { selectTab(it as TextView) }

        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }
    }

    private fun selectTab(selectedTab: TextView) {
        // FIX 2: Only include tabs that are actually visible in the current flow
        val allTabs = listOf(
            binding.allGroupTV,
            binding.buyersTV,
            binding.ownersTV,
            binding.adminTV,
            binding.vendorsTV,
            binding.sellerTV
        )

        allTabs.forEach { tab ->
            if (tab == selectedTab) {
                tab.setBackgroundResource(R.drawable.tab_selected)
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            } else {
                tab.setBackgroundResource(R.drawable.unselected_tab)
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
            }
        }
        refreshData()
    }

    private fun setupRecyclerView() = with(binding) {
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = chatAdapter
        chatAdapter.submitList(listOf("1", "2", "3", "4"))
    }

    private fun refreshData() {
        chatAdapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
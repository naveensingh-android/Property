package com.app.property.ui.fragment.bottomTabs

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.CommonChatAdapter
import com.app.property.dataModel.ChatItem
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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        flowType = arguments?.getString(ARG_FLOW)
    }

    private val chatAdapter by lazy {
        CommonChatAdapter { clickedItem ->
            val intent = Intent(requireContext(), ChatActivity::class.java)
            // optional: intent.putExtra("chat_id", clickedItem.id)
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
        setupFlowUI()
        setupRecyclerView()
        setupClicks()
        selectTab(binding.allGroupTV)
    }

    private fun setupFlowUI() = with(binding) {
        if (flowType == LandingScreenActivity.FLOW_VENDOR) {
            binding.ownersTV.visibility = View.GONE
            binding.vendorsTV.visibility = View.GONE
            binding.sellerTV.visibility = View.VISIBLE
        } else {
            binding.ownersTV.visibility = View.VISIBLE
            binding.vendorsTV.visibility = View.VISIBLE
            binding.sellerTV.visibility = View.GONE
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

        // Generating mock data with varying times and dates
        val mockChats = listOf(
            ChatItem("1", "Emma Davis", "Please confirm the meeting time.", "10:15 AM", showNotification = true, "(Admin)"),
            ChatItem("2", "John Doe", "Hey, is the property available?", "Yesterday", showNotification = false, "(Buyer)"),
            ChatItem("3", "Alex Smith", "I sent over the contract documents.", "Monday", showNotification = false, "(Owner)"),
            ChatItem(
                "4",
                "Sophia Olson",
                "Let me check with my vendor.",
                "05/06/2026",
                showNotification = true,
                "(Vendor)"
            )
        )

        chatAdapter.submitList(mockChats)
    }

    private fun refreshData() {
        // Safe to use submitList or notifyDataSetChanged if manipulating lists
        chatAdapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
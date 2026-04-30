package com.app.property.ui.fragment.bottomTabs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.ChatAdapter
import com.app.property.adapter.agentFlowAdapter.ChatMessage
import com.app.property.adapter.agentFlowAdapter.SuggestionAdapter
import com.app.property.adapter.agentFlowAdapter.SuggestionModel
import com.app.property.databinding.FragmentChatBinding

class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    private lateinit var chatAdapter: ChatAdapter
    private lateinit var suggestionAdapter: SuggestionAdapter

    // Keep only one instance of this list
    private val messages = mutableListOf<ChatMessage>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
        setupClicks()
        setupAdapter()
        loadDummyChat()
        setupSuggestionAdapter()
    }

    private fun setupClicks()=with(binding) {
        backIV.setOnClickListener {

        }



    }


    private fun setupSuggestionAdapter() {
        // Initialize with click listener (updates your input field)
        suggestionAdapter = SuggestionAdapter { selectedText ->
            // Assuming your EditText ID is msgET, update accordingly
            binding.messageET.setText(selectedText)
        }

        binding.suggestionsRV.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = suggestionAdapter
        }

        // Hardcoded 4 items as requested
        val dummySuggestions = listOf(
            SuggestionModel(
                1,
                "The price is fixed as per market standards, but I can check if there’s any flexibility."
            ),
            SuggestionModel(2, "It’s listed at $100, but I’m slightly negotiable depending on the payment."),
            SuggestionModel(3, "Is this still available for pickup today?"),
            SuggestionModel(4, "Can you provide more details about the warranty?")
        )

        suggestionAdapter.submitList(dummySuggestions)
    }

    private fun setupAdapter() {

        chatAdapter = ChatAdapter(messages)

        binding.chatRV.layoutManager = LinearLayoutManager(requireContext())
        binding.chatRV.adapter = chatAdapter
    }


    private fun loadDummyChat() {

        messages.add(
            ChatMessage("Yes, it’s still up for sale.", "14:05", false)
        )

        messages.add(
            ChatMessage("Hey! Is Spectre x360 still available?", "13:50", true)
        )

        messages.add(
            ChatMessage("Yes, it’s still up for sale.", "14:05", false)
        )

        messages.add(
            ChatMessage("How’s the battery health", "14:10", true)
        )

        messages.add(
            ChatMessage("Good Condition! Alright", "14:10", false)
        )

        chatAdapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
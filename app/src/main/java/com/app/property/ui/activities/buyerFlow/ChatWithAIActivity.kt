package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.AskVioAdapter
import com.app.property.adapter.agentFlowAdapter.AskVioDataModel
import com.app.property.databinding.ActivityChatWithAiactivityBinding

class ChatWithAIActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityChatWithAiactivityBinding.inflate(layoutInflater)
    }

    private lateinit var askVioAdapter: AskVioAdapter

    private val messages = mutableListOf<AskVioDataModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupAdapter()
        setupClicks()
        loadDummyChat()
    }

    private fun setupClicks() = with(binding) {
        cancelIV.setOnClickListener {
            finish()
        }

        sendMessageIV.setOnClickListener {
            val text = messageET.text.toString().trim()
            if (text.isNotEmpty()) {
                sendMessage(text)
            }
        }
    }

    private fun setupAdapter() {
        askVioAdapter = AskVioAdapter(messages)

        binding.askVioChatRV.apply {
            layoutManager = LinearLayoutManager(this@ChatWithAIActivity)
            adapter = askVioAdapter
        }
    }

    private fun sendMessage(text: String) {
        messages.add(AskVioDataModel(text, true))
        askVioAdapter.notifyItemInserted(messages.size - 1)
        binding.askVioChatRV.scrollToPosition(messages.size - 1)

        binding.messageET.text?.clear()
    }

    private fun loadDummyChat() {
        messages.add(AskVioDataModel(getString(R.string.yes_it_s_still_up_for_sale), false))
        messages.add(AskVioDataModel(getString(R.string.hey_is_spectre_x360_still_available), true))
        messages.add(AskVioDataModel(getString(R.string.yes_it_s_still_up_for_sale), false))
        messages.add(AskVioDataModel(getString(R.string.how_s_the_battery_health), true))
        messages.add(AskVioDataModel(getString(R.string.good_condition_alright), false))

        askVioAdapter.notifyDataSetChanged()

        // Ensure it starts at the bottom
        if (messages.isNotEmpty()) {
            binding.askVioChatRV.scrollToPosition(messages.size - 1)
        }
    }
}
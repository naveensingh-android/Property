package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.WindowManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.ChatAdapter
import com.app.property.adapter.agentFlowAdapter.ChatMessage
import com.app.property.adapter.agentFlowAdapter.SuggestionAdapter
import com.app.property.adapter.agentFlowAdapter.SuggestionModel
import com.app.property.databinding.ActivityChatBinding
import com.app.property.databinding.AlertDialogAddResponseBinding
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.app.property.utils.setSafeOnClickListener
import com.google.android.material.bottomsheet.BottomSheetDialog

class ChatActivity : AppCompatActivity() {

    private val binding: ActivityChatBinding by lazy {
        ActivityChatBinding.inflate(layoutInflater)
    }

    private lateinit var chatAdapter: ChatAdapter
    private lateinit var suggestionAdapter: SuggestionAdapter

    private val messages = mutableListOf<ChatMessage>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
        setupAdapter()
        loadDummyChat()
        setupSuggestionAdapter()
    }

    private fun setupSuggestionAdapter() {
        suggestionAdapter = SuggestionAdapter { selectedText ->
            binding.messageET.setText(selectedText)
        }

        binding.suggestionsRV.apply {
            layoutManager = LinearLayoutManager(this@ChatActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = suggestionAdapter
        }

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

        binding.chatRV.layoutManager = LinearLayoutManager(this@ChatActivity)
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

    private fun setupClicks() = with(binding){
        backIV.setOnClickListener {
            finish()
        }
        addButtonIV.setSafeOnClickListener {
            openAddResponceAlertDialog()
        }
    }


    private fun openAddResponceAlertDialog() {
        val bottomBinding = AlertDialogAddResponseBinding.inflate(LayoutInflater.from(this))

        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        dialog.setContentView(bottomBinding.root)

        // --- Add this block to remove the background blur/dim ---
        dialog.window?.let { window ->
            // This removes the dark overlay (dim)
            window.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)

            /* Optional: If you want the background to be interactive while
               the sheet is open, uncomment the line below:
               window.addFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL)
            */
        }

        bottomBinding.saveTV.setOnClickListener {
//            val intent = Intent(this, LandingScreenActivity::class.java)
//            startActivity(intent)
            dialog.dismiss()
        }

        bottomBinding.cancelIV.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

}
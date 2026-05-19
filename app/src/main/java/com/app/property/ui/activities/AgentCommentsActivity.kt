package com.app.property.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.AgentCommentsAdapter
import com.app.property.adapter.agentFlowAdapter.CommentUIModel
import com.app.property.databinding.ActivityAgentCommentsBinding

class AgentCommentsActivity : AppCompatActivity() {

    private val binding: ActivityAgentCommentsBinding by lazy {
        ActivityAgentCommentsBinding.inflate(layoutInflater)
    }

    private lateinit var adapter: AgentCommentsAdapter
    private val displayList = mutableListOf<CommentUIModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecyclerView()
        loadDummyData()
        setUpClick()
    }

    private fun setUpClick() = with(binding){
        backIV.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        adapter = AgentCommentsAdapter(
            onReplyClick = { parent -> },
            onToggleExpandClick = { parent -> toggleCommentReplies(parent) }
        )

        binding.agentCommentsRV.apply {
            layoutManager = LinearLayoutManager(this@AgentCommentsActivity)
            adapter = this@AgentCommentsActivity.adapter
        }
    }
    private fun loadDummyData() {
        val jordanReplies = listOf(
            CommentUIModel(101, "Nina P.", "2h ago", "Totally agree with you, Jordan. The interiors are fantastic...", 0, parentId = 1)
        )
        displayList.add(CommentUIModel(1, "Jordan M", "3h ago", "Clients love the modern kitchen finish...", 0, childComments = jordanReplies))
        displayList.add(CommentUIModel(2, "Nina P", "4h ago", "Elevator access and building amenities...", 0))
        displayList.add(CommentUIModel(3, "Alex R", "5h ago", "Good layout but suggest adding more staging...", 0))
        adapter.submitList(displayList.toList())
    }

    private fun toggleCommentReplies(parent: CommentUIModel) {
        val index = displayList.indexOfFirst { it.id == parent.id }
        if (index == -1) return

        if (parent.isExpanded) {
            displayList.removeAll { it.parentId == parent.id }
            parent.isExpanded = false
        } else {
            if (parent.childComments.isNotEmpty()) {
                displayList.addAll(index + 1, parent.childComments)
                parent.isExpanded = true
            }
        }
        adapter.submitList(displayList.toMutableList())
    }
}
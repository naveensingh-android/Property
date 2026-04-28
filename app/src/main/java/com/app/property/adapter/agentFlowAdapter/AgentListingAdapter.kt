package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemAgentListingListBinding

class AgentListingAdapter(private val onItemClick: (Int) -> Unit) :
    ListAdapter<String, AgentListingAdapter.AgentViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AgentViewHolder {
        val binding = ItemAgentListingListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AgentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AgentViewHolder, position: Int) {
        holder.bind(position)
    }

    // Since we are using a ListAdapter, we usually let it handle the size.
    // But for your dummy requirement, this works:
    override fun getItemCount(): Int = 4

    inner class AgentViewHolder(private val binding: ItemAgentListingListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            val names = listOf("Brook", "David Black", "Alex R", "Jordan M")
            binding.tvAgentName.text = names.getOrElse(position) { "Agent $position" }

            binding.root.setOnClickListener { onItemClick(position) }
            binding.chatTV.setOnClickListener { onItemClick(position) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<String>() {
        // Fixed: Added 'are' to the function names
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}
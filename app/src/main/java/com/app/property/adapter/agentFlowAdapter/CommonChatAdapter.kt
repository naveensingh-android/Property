package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.ChatItem
import com.app.property.databinding.ItemChatListBinding

class CommonChatAdapter(
    private val onItemClick: (ChatItem) -> Unit
) : ListAdapter<ChatItem, CommonChatAdapter.ChatViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ChatViewHolder(
        private val binding: ItemChatListBinding,
        private val onItemClick: (ChatItem) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ChatItem) = with(binding) {
            nameTV.text = item.name
            descriptionTV.text = item.description
            ownerBuyerAdminTV.text = item.role

            // Dynamically set the time, yesterday, or day name here
            timeDateTV.text = item.timeOrDate

            // Show/Hide badge based on the model data
            notificationNumberTV.isVisible = item.showNotification

            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ChatItem>() {
        override fun areItemsTheSame(oldItem: ChatItem, newItem: ChatItem): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ChatItem, newItem: ChatItem): Boolean = oldItem == newItem
    }
}
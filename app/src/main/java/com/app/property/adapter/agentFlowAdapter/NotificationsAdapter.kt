package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.NotificationItem
import com.app.property.databinding.ItemNotificationsListBinding

class NotificationsAdapter :
    ListAdapter<NotificationItem, NotificationsAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNotificationsListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // getItem(position) is safe because it uses the internal list size
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemNotificationsListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: NotificationItem) = with(binding) {
            titleTV.text = item.title
            descriptionTV.text = item.description
            timeTV.text = item.time

            buttonLayout.visibility = if (item.showButtons) View.VISIBLE else View.GONE
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<NotificationItem>() {
        override fun areItemsTheSame(oldItem: NotificationItem, newItem: NotificationItem) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: NotificationItem, newItem: NotificationItem) = oldItem == newItem
    }
}
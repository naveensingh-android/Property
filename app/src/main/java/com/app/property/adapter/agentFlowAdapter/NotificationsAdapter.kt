package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemNotificationsListBinding

class NotificationsAdapter :
    ListAdapter<Int, NotificationsAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNotificationsListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind()
    }
    override fun getItemCount(): Int = 12

    class ViewHolder(private val binding: ItemNotificationsListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            titleTV.text = "Profile verification approved"
            descriptionTV.text = "You are now a Verified Agent"
            timeTV.text = "2 min ago"

            notificationIV.setOnClickListener {
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean =
            oldItem == newItem
    }
}
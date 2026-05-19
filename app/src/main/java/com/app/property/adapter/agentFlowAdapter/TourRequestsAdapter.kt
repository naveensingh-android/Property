package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemTourRequestsListBinding

class TourRequestsAdapter :
    ListAdapter<Int, TourRequestsAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTourRequestsListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind()
    }

    override fun getItemCount(): Int = 4

    class ViewHolder(private val binding: ItemTourRequestsListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            propertyNameTV.text = "221 Douglas"
            propertyLocTV.text = "Staten Island, New York"
            userNameTV.text = "Alex Wilson"
            userEmailTV.text = "alex.wilson@gmail.com | "
            userPhoneTV.text = "+1 987 654 3210"
            tourDateTV.text = " 18 May 2025"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
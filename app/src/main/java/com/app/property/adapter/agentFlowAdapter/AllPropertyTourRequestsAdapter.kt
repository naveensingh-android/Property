package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemAllPropertyTourRequestsListBinding

class AllPropertyTourRequestsAdapter(
    private val onItemClick: () -> Unit
) : ListAdapter<Int, AllPropertyTourRequestsAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAllPropertyTourRequestsListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(onItemClick)
    }

    override fun getItemCount(): Int = 10

    class ViewHolder(
        private val binding: ItemAllPropertyTourRequestsListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(onItemClick: () -> Unit) = with(binding) {
            seeAllRequestsTV.setOnClickListener {
                onItemClick()
            }

            root.setOnClickListener {
                onItemClick()
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemPropertyAssignListBinding

class ComingSoonPropertyAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Int, ComingSoonPropertyAdapter.PropertyViewHolder>(PropertyDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val binding = ItemPropertyAssignListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PropertyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, onItemClick)
    }

    class PropertyViewHolder(private val binding: ItemPropertyAssignListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Int, onItemClick: (Int) -> Unit) {

            // Click listener
            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    object PropertyDiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
    }
}
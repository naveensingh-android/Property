package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemShowPropertyListBinding

class PropertyAdapter : ListAdapter<Int, PropertyAdapter.PropertyViewHolder>(PropertyDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val binding = ItemShowPropertyListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PropertyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        holder.bind()
    }

    // Fixed size of 4 items
    override fun getItemCount(): Int = 4

    class PropertyViewHolder(private val binding: ItemShowPropertyListBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            // Static data is handled via XML tools:text or hardcoded strings
        }
    }

    object PropertyDiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
    }
}
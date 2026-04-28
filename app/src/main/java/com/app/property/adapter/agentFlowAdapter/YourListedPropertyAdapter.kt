package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemYourListedPropertiesListBinding

class YourListedPropertyAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Int, YourListedPropertyAdapter.PropertyViewHolder>(DiffCallback) {

    init {
        submitList((0..3).toList())
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val binding = ItemYourListedPropertiesListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PropertyViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    class PropertyViewHolder(
        private val binding: ItemYourListedPropertiesListBinding,
        private val onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Int) = with(binding) {

            // 👉 Set data (dummy)
            // titleTV.text = "Property $item"

            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = true
    }
}
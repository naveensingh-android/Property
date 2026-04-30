package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemYourListedPropertiesListBinding

class ComingSoonPropertiesViewAllAdapter : ListAdapter<Int, ComingSoonPropertiesViewAllAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemYourListedPropertiesListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind()
    }

    // Hardcoding size to 4 as requested
    override fun getItemCount(): Int = 4

    class ViewHolder(private val binding: ItemYourListedPropertiesListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() {
            // Since you don't have a data model,
            // the views will show the default text from your XML
            // Or you can manually set text here:
            // binding.propertyNameTV.text = "Property $adapterPosition"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
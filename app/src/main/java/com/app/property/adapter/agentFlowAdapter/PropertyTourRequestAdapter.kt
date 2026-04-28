package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemPropertyTourRequestListBinding

// Using Unit or Any since we aren't passing a real data list
class PropertyTourRequestAdapter : ListAdapter<Any, PropertyTourRequestAdapter.ViewHolder>(DiffCallback()) {

    // Hardcoding the size to 4 as requested
    override fun getItemCount(): Int = 4

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPropertyTourRequestListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind()
    }

    class ViewHolder(private val binding: ItemPropertyTourRequestListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            // Static data binding for the dummy items
            nameTV.text = "Alex Wilson"
            emailPhoneNumberTV.text = "alex.wilson@gmail.com | +1 987 654 3210"
            tourDateValueTV.text = "18 May 2025"
            requestedForTV.text = "Requested For Seller's Agent"

            acceptBtn.setOnClickListener {
                // Click Logic
            }

            rejectBtn.setOnClickListener {
                // Click Logic
            }
        }
    }

    // Boilerplate DiffUtil (required by ListAdapter structure)
    private class DiffCallback : DiffUtil.ItemCallback<Any>() {
        override fun areItemsTheSame(oldItem: Any, newItem: Any) = false
        override fun areContentsTheSame(oldItem: Any, newItem: Any) = false
    }
}
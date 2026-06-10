package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemVendorListBinding

class VendorRequestsAdapter(
    private val onItemClick: (Int) -> Unit // Lambda to handle navigation to VendorDetailActivity
) : ListAdapter<Int, VendorRequestsAdapter.ViewHolder>(DiffCallback()) {

    private var currentTab = 0

    fun updateTab(position: Int) {
        currentTab = position
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemVendorListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), currentTab, onItemClick)
    }

    class ViewHolder(private val binding: ItemVendorListBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Int, currentTab: Int, onItemClick: (Int) -> Unit) {

            // Dummy data binding logic
            if (absoluteAdapterPosition % 2 == 0) {
                binding.serviceNameTV.text = "Deep Home Cleaning"
            } else {
                binding.serviceNameTV.text = "AC Repair & Maintenance"
            }

            // 1. Root item click opens the VendorDetailActivity
            binding.root.setOnClickListener {
                onItemClick(item)
            }

            // 2. Tab specific visibility and button click logic
            if (currentTab == 0) {
                binding.cancelTV.visibility = View.VISIBLE

                // Handle click safely without opening the activity
                binding.cancelTV.setOnClickListener {
                    // TODO: Handle cancel logic here if needed (e.g., via another callback)
                }
            } else {
                binding.cancelTV.visibility = View.GONE
            }

            // 3. Prevent requestAllTV from opening the activity
            binding.requestAllTV.setOnClickListener {
                // TODO: Handle request all logic here if needed
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
    }
}
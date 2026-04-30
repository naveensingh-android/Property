package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemVendorListBinding

class VendorRequestsAdapter(
    private val onItemClick: (Int) -> Unit // Lambda to handle navigation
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

            if (absoluteAdapterPosition % 2 == 0) {
                binding.serviceNameTV.text = "Deep Home Cleaning"
            } else {
                binding.serviceNameTV.text = "AC Repair & Maintenance"
            }

            if (currentTab == 0) {
                binding.cancelTV.visibility = View.VISIBLE
                binding.cancelTV.setOnClickListener {
                    onItemClick(item)
                }
            } else {
                binding.cancelTV.visibility = View.GONE
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int) = oldItem == newItem
    }
}
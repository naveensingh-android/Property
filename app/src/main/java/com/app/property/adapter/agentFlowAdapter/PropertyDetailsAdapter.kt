package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemPropertyDetailsListBinding

class PropertyDetailsAdapter : ListAdapter<Pair<String, String>, PropertyDetailsAdapter.ViewHolder>(DiffCallback()) {

    private val iconMap = mapOf(
        "Status:" to R.drawable.ic_status,
        "Taxes" to R.drawable.ic_status,
        "HOA Fees" to R.drawable.ic_status,
        "Year Built" to R.drawable.ic_calendar,
        "County" to R.drawable.ic_status,
        "Property Type:" to R.drawable.ic_status,
        "DOM:" to R.drawable.ic_status,
        "Property Size:" to R.drawable.ic_status,
        "Bedrooms:" to R.drawable.ic_status,
        "Bathrooms:" to R.drawable.ic_status
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPropertyDetailsListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(private val binding: ItemPropertyDetailsListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Pair<String, String>) {
            binding.detailLabel.text = item.first
            binding.detailValue.text = item.second

            // Set icon based on label, default to a generic one if not found
            val iconRes = iconMap[item.first] ?: R.drawable.ic_status
            binding.detailIcon.setImageResource(iconRes)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Pair<String, String>>() {
        override fun areItemsTheSame(oldItem: Pair<String, String>, newItem: Pair<String, String>) =
            oldItem.first == newItem.first

        override fun areContentsTheSame(oldItem: Pair<String, String>, newItem: Pair<String, String>) =
            oldItem == newItem
    }
}
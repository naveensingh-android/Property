package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemAmenitieisListBinding

typealias AmenityItem = Pair<String, Int>

class AmenitiesAdapter :
    ListAdapter<AmenityItem, AmenitiesAdapter.AmenitiesViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AmenitiesViewHolder {
        val binding = ItemAmenitieisListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AmenitiesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AmenitiesViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AmenitiesViewHolder(
        private val binding: ItemAmenitieisListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AmenityItem) = with(binding) {
            locationTV.text = item.first
            locationIV.setImageResource(item.second)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<AmenityItem>() {
        override fun areItemsTheSame(
            oldItem: AmenityItem,
            newItem: AmenityItem
        ): Boolean = oldItem.first == newItem.first

        override fun areContentsTheSame(
            oldItem: AmenityItem,
            newItem: AmenityItem
        ): Boolean = oldItem == newItem
    }
}

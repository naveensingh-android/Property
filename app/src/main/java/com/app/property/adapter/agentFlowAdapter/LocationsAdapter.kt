package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemLocationsListBinding

class LocationsAdapter :
    ListAdapter<Triple<String, String, String>, LocationsAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(
        private val binding: ItemLocationsListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Triple<String, String, String>) = with(binding) {
            nameTV.text = item.first
            locationTV.text = item.second
            distanceTV.text = item.third
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLocationsListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun getItemCount(): Int {
        return minOf(currentList.size, 4)
    }

    class DiffCallback : DiffUtil.ItemCallback<Triple<String, String, String>>() {
        override fun areItemsTheSame(
            oldItem: Triple<String, String, String>,
            newItem: Triple<String, String, String>
        ): Boolean {
            return oldItem.first == newItem.first
        }

        override fun areContentsTheSame(
            oldItem: Triple<String, String, String>,
            newItem: Triple<String, String, String>
        ): Boolean {
            return oldItem == newItem
        }
    }
}

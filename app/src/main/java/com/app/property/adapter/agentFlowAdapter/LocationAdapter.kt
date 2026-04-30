package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemLocationListBinding

class LocationAdapter : ListAdapter<String, LocationAdapter.LocationViewHolder>(LocationDiffCallback) {

    private val selectedPositions = mutableSetOf<Int>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {
        val binding = ItemLocationListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return LocationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {
        holder.bind(getItem(position), position)
    }

    fun getSelectedItems(): List<String> {
        return selectedPositions.map { getItem(it) }
    }

    inner class LocationViewHolder(private val binding: ItemLocationListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(location: String, position: Int) {
            binding.locationTV.text = location

            if (selectedPositions.contains(position)) {
                binding.imageView.setImageResource(R.drawable.ic_check_select)
            } else {
                binding.imageView.setImageResource(R.drawable.ic_circle_unselected)
            }

            binding.root.setOnClickListener {
                if (selectedPositions.contains(position)) {
                    selectedPositions.remove(position)
                } else {
                    selectedPositions.add(position)
                }
                notifyItemChanged(position)
            }
        }
    }

    object LocationDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
    }
}
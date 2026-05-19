package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemLocationDateListBinding

class LocationDetailAdapter : ListAdapter<LocationDetail, LocationDetailAdapter.DetailViewHolder>(DetailDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DetailViewHolder {
        val binding = ItemLocationDateListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DetailViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DetailViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DetailViewHolder(private val binding: ItemLocationDateListBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: LocationDetail) {
            binding.locationNameTV.text = item.name
            binding.categoryLocationTV.text = item.category
            binding.distanceTV.text = item.distance
        }
    }

    object DetailDiffCallback : DiffUtil.ItemCallback<LocationDetail>() {
        override fun areItemsTheSame(oldItem: LocationDetail, newItem: LocationDetail) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: LocationDetail, newItem: LocationDetail) = oldItem == newItem
    }
}


data class LocationTab(
    val id: Int,
    val name: String,
    var isSelected: Boolean = false
)
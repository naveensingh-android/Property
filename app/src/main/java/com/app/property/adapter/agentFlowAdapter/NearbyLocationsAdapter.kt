package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemNearbyLocationsListBinding

class NearbyLocationsAdapter(
    private val onItemClick: (String) -> Unit
) : ListAdapter<String, NearbyLocationsAdapter.ViewHolder>(DiffCallback()) {

    private var selectedPosition = 0

    inner class ViewHolder(
        private val binding: ItemNearbyLocationsListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: String, position: Int) = with(binding) {
            locationTV.text = item
            locationTV.isSelected = position == selectedPosition

            locationTV.setOnClickListener {
                if (selectedPosition == position) return@setOnClickListener

                val oldPosition = selectedPosition
                selectedPosition = position

                notifyItemChanged(oldPosition)
                notifyItemChanged(selectedPosition)

                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNearbyLocationsListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), position)
    }

    class DiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String) =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: String, newItem: String) =
            oldItem == newItem
    }
}

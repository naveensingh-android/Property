package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemAmenityListBinding

class AmenityAdapter :
    ListAdapter<String, AmenityAdapter.AmenityViewHolder>(DiffCallback()) {

    private var selectedPosition = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AmenityViewHolder {
        val binding = ItemAmenityListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AmenityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AmenityViewHolder, position: Int) {
        holder.bind(getItem(position), position)
    }

    inner class AmenityViewHolder(
        private val binding: ItemAmenityListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: String, position: Int) = with(binding) {
            locationTV.text = item

            // Check if this item is currently selected
            val isSelected = selectedPosition == position
            locationTV.isSelected = isSelected

            // Programmatically change text color based on selection
            if (isSelected) {
                locationTV.setTextColor(ContextCompat.getColor(root.context, R.color.white))
            } else {
                locationTV.setTextColor(ContextCompat.getColor(root.context, R.color.black))
            }

            locationTV.setOnClickListener {
                if (selectedPosition != position) {
                    val previousPosition = selectedPosition
                    selectedPosition = position

                    // Refresh only the items that changed to keep it smooth
                    notifyItemChanged(previousPosition)
                    notifyItemChanged(selectedPosition)
                }
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}
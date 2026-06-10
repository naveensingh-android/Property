package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemSavePropertyListBinding

class SavePropertyAdapter(
    private val onItemClick: (Int) -> Unit // Lambda function to handle item clicks
) : ListAdapter<Int, SavePropertyAdapter.PropertyViewHolder>(DiffCallback()) {

    inner class PropertyViewHolder(
        private val binding: ItemSavePropertyListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        // Track the saved state locally for each item
        private var isSaved = false

        fun bind(position: Int) = with(binding) {
            propertyPriceTV.text = "$4,000"
            squareTV.text = "1560 sq. ft"
            propertyAreaTV.text = "Stuyvesant Avenue"
            locationTV.text = "Brooklyn, New York"

            // Set initial icon state based on the variable
            updateBookmarkIcon()

            // Bookmark icon click logic
            saveIV.setOnClickListener {
                isSaved = !isSaved
                updateBookmarkIcon()
            }

            // Entire Item View click logic
            root.setOnClickListener {
                val currentPosition = adapterPosition
                if (currentPosition != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(currentPosition))
                }
            }
        }

        private fun updateBookmarkIcon() {
            val iconRes = if (isSaved) {
                R.drawable.ic_bookmark_active
            } else {
                R.drawable.ic_bookmark_unactive
            }
            binding.saveIV.setImageResource(iconRes)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val binding = ItemSavePropertyListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PropertyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        holder.bind(position)
    }

}

class DiffCallback : DiffUtil.ItemCallback<Int>() {
    override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean {
        return oldItem == newItem
    }
}
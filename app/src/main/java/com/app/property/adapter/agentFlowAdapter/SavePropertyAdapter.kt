package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemSavePropertyListBinding

class SavePropertyAdapter :
    ListAdapter<Int, SavePropertyAdapter.PropertyViewHolder>(DiffCallback()) {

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

            // In your XML, ensure the ID is saveIV or favoritesHeart
            // I've used saveIV here based on your description
            saveIV.setOnClickListener {
                isSaved = !isSaved
                updateBookmarkIcon()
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

    override fun getItemCount(): Int = 4

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean {
            return oldItem == newItem
        }
    }
}
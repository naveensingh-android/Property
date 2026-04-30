package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemSavedPropertiesListBinding

class SavedPropertiesAdapter :
    ListAdapter<Int, SavedPropertiesAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSavedPropertiesListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind()
    }

    override fun getItemCount(): Int = 4

    class ViewHolder(private val binding: ItemSavedPropertiesListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        // Track state locally for the item
        private var isBookmarked = false

        fun bind() = with(binding) {
            priceTV.text = "$4,000"
            propertyNameTV.text = "Stuyvesant Avenue"
            areaTV.text = "1560 sq. ft"
            locationTV.text = "Brooklyn, New York"

            // Set initial icon state
            updateBookmarkIcon()

            saveIV.setOnClickListener {
                isBookmarked = !isBookmarked
                updateBookmarkIcon()
            }
        }

        private fun updateBookmarkIcon() {
            val iconRes = if (isBookmarked) {
                R.drawable.ic_bookmark_active
            } else {
                R.drawable.ic_bookmark_unactive
            }
            binding.saveIV.setImageResource(iconRes)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
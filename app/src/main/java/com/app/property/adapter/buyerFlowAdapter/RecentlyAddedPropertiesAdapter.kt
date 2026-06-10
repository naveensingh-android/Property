package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemRecentlyAddedPropertiesBinding

class RecentlyAddedPropertiesAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Int, RecentlyAddedPropertiesAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecentlyAddedPropertiesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), onItemClick)
    }

    class ViewHolder(
        private val binding: ItemRecentlyAddedPropertiesBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private var isBookmarked = false

        fun bind(
            item: Int,
            onItemClick: (Int) -> Unit
        ) = with(binding) {

            priceTV.text = "$4,000"
            propertyNameTV.text = "Stuyvesant Avenue"
            areaTV.text = "1560 sq. ft"
            locationTV.text = "Brooklyn, New York"

            updateBookmarkIcon()

            saveIV.setOnClickListener {
                isBookmarked = !isBookmarked
                updateBookmarkIcon()
            }

            root.setOnClickListener {
                onItemClick(item)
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
        override fun areItemsTheSame(
            oldItem: Int,
            newItem: Int
        ): Boolean = oldItem == newItem

        override fun areContentsTheSame(
            oldItem: Int,
            newItem: Int
        ): Boolean = oldItem == newItem
    }
}
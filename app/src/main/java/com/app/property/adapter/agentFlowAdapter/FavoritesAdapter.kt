package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemFavoriteListBinding

class FavoritesAdapter :
    ListAdapter<Int, FavoritesAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFavoriteListBinding.inflate(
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

    class ViewHolder(
        private val binding: ItemFavoriteListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        // Track state locally for the dummy items
        private var isFavorite = false

        fun bind() = with(binding) {

            locationTV.text = "Staten Island, New York"
            squareTV.text = "5500 sq. ft"
            propertyAreaTV.text = "221 Douglas"
            propertyPriceTV.text = "$3,995"

            // Set initial icon state
            updateHeartIcon()

            favoritesHeart.setOnClickListener {
                isFavorite = !isFavorite
                updateHeartIcon()
            }
        }

        private fun updateHeartIcon() {
            val iconRes = if (isFavorite) {
                R.drawable.ic_heart_red
            } else {
                R.drawable.ic_heart_white
            }
            binding.favoritesHeart.setImageResource(iconRes)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean =
            oldItem == newItem
    }
}
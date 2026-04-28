package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemPortfolioListBinding

class PortfolioAdapter(private val onItemClick: (PortfolioItem) -> Unit) :
    ListAdapter<PortfolioItem, PortfolioAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPortfolioListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemPortfolioListBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: PortfolioItem) {
            binding.portfolioVideoIV.setImageResource(item.mediaUrl)
            binding.photosVideoTV.text = item.title
            binding.videoIconIV.visibility = if (item.isVideo) View.VISIBLE else View.GONE

            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<PortfolioItem>() {
        override fun areItemsTheSame(oldItem: PortfolioItem, newItem: PortfolioItem) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: PortfolioItem, newItem: PortfolioItem) = oldItem == newItem
    }
}

data class PortfolioItem(
    val id: Int,
    val mediaUrl: Int, // Resource ID or String URL
    val title: String, // "Photos" or "Videos"
    val isVideo: Boolean
)
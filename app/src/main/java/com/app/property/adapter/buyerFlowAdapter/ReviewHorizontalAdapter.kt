package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemReviewRatingListBinding
import com.app.property.databinding.ItemReviewRatingListingHorizontalBinding

class ReviewHorizontalAdapter : ListAdapter<Any, ReviewHorizontalAdapter.ReviewViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemReviewRatingListingHorizontalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ReviewViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        holder.bind()
    }

    // Hardcoded size as requested
    override fun getItemCount(): Int = 4

    inner class ReviewViewHolder(private val binding: ItemReviewRatingListingHorizontalBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            // Data is currently static in your XML (Emily Carter, etc.)
            // When you add a model, bind your data here:
            // binding.userNameTV.text = item.name
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Any>() {
        override fun areItemsTheSame(oldItem: Any, newItem: Any): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Any, newItem: Any): Boolean = true
    }
}
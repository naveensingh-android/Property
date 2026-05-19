package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemRatingListBinding
import com.app.property.databinding.ItemRatingScreenListBinding
import com.app.property.databinding.ItemReviewRatingListBinding

class RatingReviewsAdapter : ListAdapter<Any, RatingReviewsAdapter.ReviewViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemRatingScreenListBinding.inflate(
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

    inner class ReviewViewHolder(private val binding: ItemRatingScreenListBinding) :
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
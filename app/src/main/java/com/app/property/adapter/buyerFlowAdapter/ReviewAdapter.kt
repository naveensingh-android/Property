package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.ReviewModel
import com.app.property.databinding.ItemReviewTypeBinding

class ReviewAdapter(private val reviewList: List<ReviewModel>) :
    RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    class ReviewViewHolder(val binding: ItemReviewTypeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemReviewTypeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ReviewViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviewList[position]
        holder.binding.apply {
            reviewTypeTV.text = review.type
            reviewDescriptionTV.text = review.description
            ratingBar.rating = review.rating
        }
    }

    override fun getItemCount(): Int = reviewList.size
}
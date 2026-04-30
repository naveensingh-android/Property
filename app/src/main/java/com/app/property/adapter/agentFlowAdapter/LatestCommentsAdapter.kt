package com.app.property.adapter.agentFlowAdapter

import android.graphics.Typeface
import android.text.SpannableStringBuilder
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemLatestCommentsListBinding

class LatestCommentsAdapter :
    ListAdapter<Int, LatestCommentsAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLatestCommentsListBinding.inflate(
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

    class ViewHolder(private val binding: ItemLatestCommentsListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            propertyNameTV.text = "4 BHK Duplex"
            propertyLocTV.text = "Newark, New Jersey"

            val name = "Nina P "
            val feedback = "Elevator access and building amenities are a huge plus."

            val builder = SpannableStringBuilder()
            builder.append(name)
            builder.setSpan(
                StyleSpan(Typeface.BOLD),
                0,
                name.length,
                0
            )
            builder.append(feedback)

            nameNFeedbackTV.text = builder
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
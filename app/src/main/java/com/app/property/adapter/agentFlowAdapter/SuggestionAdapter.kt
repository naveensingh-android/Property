package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemSuggestionChipBinding

class SuggestionAdapter(private val onItemClick: (String) -> Unit) :
    ListAdapter<SuggestionModel, SuggestionAdapter.SuggestionViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SuggestionViewHolder {
        val binding = ItemSuggestionChipBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return SuggestionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SuggestionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // This ensures we always show 4 items as requested
    override fun getItemCount(): Int = 4

    inner class SuggestionViewHolder(private val binding: ItemSuggestionChipBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: SuggestionModel) {
            binding.suggestionTV.text = item.text
            binding.root.setOnClickListener { onItemClick(item.text) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<SuggestionModel>() {
        override fun areItemsTheSame(oldItem: SuggestionModel, newItem: SuggestionModel) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SuggestionModel, newItem: SuggestionModel) = oldItem == newItem
    }
}

data class SuggestionModel(
    val id: Int,
    val text: String
)
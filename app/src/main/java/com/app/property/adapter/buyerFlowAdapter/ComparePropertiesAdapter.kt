package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemComparePropertiesListBinding

class ComparePropertiesAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Int, ComparePropertiesAdapter.CompareViewHolder>(CompareDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompareViewHolder {
        val binding = ItemComparePropertiesListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CompareViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: CompareViewHolder, position: Int) {
        holder.bind(position)
    }

    class CompareViewHolder(
        private val binding: ItemComparePropertiesListBinding,
        private val onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            binding.compareTitleTV.text = "Penthouse vs Studio"
            binding.compareCountTV.text = "Compared 4 Properties"

            binding.compareItemCL.setOnClickListener {
                onItemClick(position)
            }
        }
    }

    private object CompareDiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
package com.app.property.ui.activities.buyerFlow

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemChecklistListBinding

class CheckListAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Int, CheckListAdapter.CheckListViewHolder>(CheckListDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CheckListViewHolder {
        val binding = ItemChecklistListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CheckListViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: CheckListViewHolder, position: Int) {
        holder.bind(position)
    }

    class CheckListViewHolder(
        private val binding: ItemChecklistListBinding,
        private val onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            binding.compareTitleTV.text = "Compare Properties"
            binding.countTV.text = "5"

            binding.compareItemCL.setOnClickListener {
                onItemClick(position)
            }
        }
    }

    private object CheckListDiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
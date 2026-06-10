package com.app.property.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemAddedChecklistChildBinding

class AddedChecklistAdapter(
    private val onDeleteClick: (position: Int) -> Unit
) : ListAdapter<String, AddedChecklistAdapter.AddedChecklistViewHolder>(AddedChecklistDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddedChecklistViewHolder {
        val binding = ItemAddedChecklistChildBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AddedChecklistViewHolder(binding, onDeleteClick)
    }

    override fun onBindViewHolder(holder: AddedChecklistViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class AddedChecklistViewHolder(
        private val binding: ItemAddedChecklistChildBinding,
        private val onDeleteClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(itemName: String) {
            binding.addedChecklistNameTV.text = itemName

            binding.deleteIV.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onDeleteClick(position)
                }
            }
        }
    }

    private object AddedChecklistDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
    }
}

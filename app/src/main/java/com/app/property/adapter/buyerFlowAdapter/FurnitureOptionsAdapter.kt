package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.FurnitureOption
import com.app.property.databinding.ItemFurnitureOptionBinding

class FurnitureOptionsAdapter(
    private val onDeleteClicked: (position: Int) -> Unit
) : ListAdapter<FurnitureOption, FurnitureOptionsAdapter.FurnitureViewHolder>(FurnitureDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FurnitureViewHolder {
        val binding = ItemFurnitureOptionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FurnitureViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FurnitureViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FurnitureViewHolder(
        private val binding: ItemFurnitureOptionBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FurnitureOption) = with(binding) {
            // Un-assign previous watchers to prevent recursive loops on bind
            titleET.text = null
            linkET.text = null

            titleET.setText(item.title)
            linkET.setText(item.link)

            titleET.doAfterTextChanged { item.title = it.toString() }
            linkET.doAfterTextChanged { item.link = it.toString() }

            removeIV.setOnClickListener {
                val currentPos = bindingAdapterPosition
                if (currentPos != RecyclerView.NO_POSITION) {
                    onDeleteClicked(currentPos)
                }
            }
        }
    }

    class FurnitureDiffCallback : DiffUtil.ItemCallback<FurnitureOption>() {
        override fun areItemsTheSame(oldItem: FurnitureOption, newItem: FurnitureOption): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: FurnitureOption, newItem: FurnitureOption): Boolean {
            return oldItem == newItem
        }
    }
}
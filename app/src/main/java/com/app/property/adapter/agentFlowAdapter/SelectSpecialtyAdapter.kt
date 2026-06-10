package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.SelectSpecialtyModel
import com.app.property.databinding.ItemSelectSpecialtyListBinding
import com.app.property.databinding.ItemSpecalListBinding

class SelectSpecialtyAdapter(
    private val onItemClick: (SelectSpecialtyModel) -> Unit
) : ListAdapter<SelectSpecialtyModel, SelectSpecialtyAdapter.ViewHolder>(DiffCallback()) {

    private var selectedPosition = -1

    inner class ViewHolder(private val binding: ItemSpecalListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SelectSpecialtyModel, isSelected: Boolean) {
            binding.textTitle.text = item.title
            val iconRes = if (isSelected) {
                R.drawable.ic_circle_selected
            } else {
                R.drawable.ic_circle_unselected
            }
            binding.selectionIcon.setImageResource(iconRes)

            binding.root.setOnClickListener {
                val previousSelected = selectedPosition
                if (selectedPosition == absoluteAdapterPosition) {
                    // Unselect if clicked again
                    selectedPosition = -1
                    notifyItemChanged(absoluteAdapterPosition)
                } else {
                    selectedPosition = absoluteAdapterPosition
                    notifyItemChanged(previousSelected)
                    notifyItemChanged(selectedPosition)
                }
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSpecalListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, position == selectedPosition)
    }

    class DiffCallback : DiffUtil.ItemCallback<SelectSpecialtyModel>() {
        override fun areItemsTheSame(oldItem: SelectSpecialtyModel, newItem: SelectSpecialtyModel): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: SelectSpecialtyModel, newItem: SelectSpecialtyModel): Boolean =
            oldItem == newItem
    }
}
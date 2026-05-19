package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemSpecializeFollowingListBinding

data class SpecializeOption(val id: Int, val title: String, val isSelected: Boolean = false)

class SpecializeFollowingAdapter(
    private val onItemClick: (SpecializeOption) -> Unit
) : ListAdapter<SpecializeOption, SpecializeFollowingAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(
        private val binding: ItemSpecializeFollowingListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SpecializeOption) = with(binding) {
            specializeFollowingTV.text = item.title
            applySelectionStyle(item.isSelected)

            root.setOnClickListener {
                onItemClick(item)
            }
        }

        fun applySelectionStyle(isSelected: Boolean) = with(binding) {
            specializeFollowingTV.setBackgroundResource(
                if (isSelected) R.drawable.bg_light_sky else R.drawable.bg_white_rounded
            )
            specializeFollowingTV.setTextColor(
                ContextCompat.getColor(
                    root.context,
                    if (isSelected) R.color.white else R.color.black
                )
            )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSpecializeFollowingListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: MutableList<Any>) {
        if (payloads.isNotEmpty()) {
            holder.applySelectionStyle(getItem(position).isSelected)
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<SpecializeOption>() {
            override fun areItemsTheSame(oldItem: SpecializeOption, newItem: SpecializeOption) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: SpecializeOption, newItem: SpecializeOption) =
                oldItem == newItem

            override fun getChangePayload(oldItem: SpecializeOption, newItem: SpecializeOption): Any? {
                return if (oldItem.isSelected != newItem.isSelected) true else null
            }
        }
    }
}
package com.app.property.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.DescribeCommunicationModel
import com.app.property.databinding.ItemDescribeCommunicationListBinding

class DescribeCommunicationAdapter(
    private val onItemClick: (DescribeCommunicationModel) -> Unit
) : ListAdapter<DescribeCommunicationModel, DescribeCommunicationAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(
        private val binding: ItemDescribeCommunicationListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        // Full bind for new items or total refreshes
        fun bind(item: DescribeCommunicationModel) = with(binding) {
            communicationStyleTV.text = item.title
            applySelectionStyle(item.isSelected)

            root.setOnClickListener {
                onItemClick(item)
            }
        }

        // Partial bind: Only updates the UI affected by selection (No flicker!)
        fun applySelectionStyle(isSelected: Boolean) = with(binding) {
            if (isSelected) {
                communicationStyleTV.setBackgroundResource(R.drawable.bg_light_sky)
                communicationStyleTV.setTextColor(
                    ContextCompat.getColor(root.context, R.color.white)
                )
            } else {
                communicationStyleTV.setBackgroundResource(R.drawable.bg_white_rounded)
                communicationStyleTV.setTextColor(
                    ContextCompat.getColor(root.context, R.color.black)
                )
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDescribeCommunicationListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // ✅ Crucial: Handles the payload from DiffUtil
    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: MutableList<Any>) {
        if (payloads.isNotEmpty()) {
            holder.applySelectionStyle(getItem(position).isSelected)
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<DescribeCommunicationModel>() {
            override fun areItemsTheSame(
                oldItem: DescribeCommunicationModel,
                newItem: DescribeCommunicationModel
            ) = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: DescribeCommunicationModel,
                newItem: DescribeCommunicationModel
            ) = oldItem == newItem

            // ✅ Crucial: Tell the adapter that only the selection changed
            override fun getChangePayload(oldItem: DescribeCommunicationModel, newItem: DescribeCommunicationModel): Any? {
                return if (oldItem.isSelected != newItem.isSelected) true else null
            }
        }
    }
}
package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.PreferNewClientModel
import com.app.property.databinding.ItemPreferNewClientListBinding

class PreferNewClientAdapter(
    private val onItemClick: (PreferNewClientModel) -> Unit
) : ListAdapter<PreferNewClientModel, PreferNewClientAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(
        private val binding: ItemPreferNewClientListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        // Full bind for new items
        fun bind(item: PreferNewClientModel) = with(binding) {
            preferClientTV.text = item.title
            applySelectionStyle(item.isSelected)

            root.setOnClickListener {
                onItemClick(item)
            }
        }

        // Partial bind (updates only the style to prevent flicker)
        fun applySelectionStyle(isSelected: Boolean) = with(binding) {
            if (isSelected) {
                preferClientTV.setBackgroundResource(R.drawable.bg_light_sky)
                preferClientTV.setTextColor(
                    ContextCompat.getColor(root.context, R.color.white)
                )
            } else {
                preferClientTV.setBackgroundResource(R.drawable.bg_white_rounded)
                preferClientTV.setTextColor(
                    ContextCompat.getColor(root.context, R.color.black)
                )
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPreferNewClientListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // ✅ Crucial fix: Detects and applies the selection change payload
    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: MutableList<Any>) {
        if (payloads.isNotEmpty()) {
            holder.applySelectionStyle(getItem(position).isSelected)
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<PreferNewClientModel>() {
            override fun areItemsTheSame(
                oldItem: PreferNewClientModel,
                newItem: PreferNewClientModel
            ) = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: PreferNewClientModel,
                newItem: PreferNewClientModel
            ) = oldItem == newItem

            // ✅ Crucial fix: Identify specifically that selection changed
            override fun getChangePayload(oldItem: PreferNewClientModel, newItem: PreferNewClientModel): Any? {
                return if (oldItem.isSelected != newItem.isSelected) true else null
            }
        }
    }
}
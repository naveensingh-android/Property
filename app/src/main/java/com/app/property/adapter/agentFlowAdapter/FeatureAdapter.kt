package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemAmenitiesListBinding

// Simple model for features
data class FeatureModel(val id: Int, val name: String, val isSelected: Boolean = false)

class FeatureAdapter : ListAdapter<FeatureModel, FeatureAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemAmenitiesListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FeatureModel) = with(binding) {
            featureTV.text = item.name
            updateCheckbox(item.isSelected)

            root.setOnClickListener {
                onItemClickListener?.invoke(item)
            }
        }

        // Method to update only the image (prevents flicker)
        fun updateCheckbox(isSelected: Boolean) = with(binding) {
            checkIV.setImageResource(
                if (isSelected) R.drawable.ic_selected_checkbox
                else R.drawable.ic_unselected_checkbox
            )
        }
    }

    private var onItemClickListener: ((FeatureModel) -> Unit)? = null

    fun setOnItemClickListener(listener: (FeatureModel) -> Unit) {
        onItemClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemAmenitiesListBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // Payload optimization
    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: MutableList<Any>) {
        if (payloads.isNotEmpty()) {
            holder.updateCheckbox(getItem(position).isSelected)
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<FeatureModel>() {
            override fun areItemsTheSame(oldItem: FeatureModel, newItem: FeatureModel) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: FeatureModel, newItem: FeatureModel) =
                oldItem == newItem

            override fun getChangePayload(oldItem: FeatureModel, newItem: FeatureModel): Any? {
                return if (oldItem.isSelected != newItem.isSelected) true else null
            }
        }
    }
}
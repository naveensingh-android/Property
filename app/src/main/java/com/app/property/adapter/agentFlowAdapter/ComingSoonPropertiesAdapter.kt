package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemComingSoonPropertiesListBinding

class ComingSoonPropertiesAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Int, ComingSoonPropertiesAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(
        private val binding: ItemComingSoonPropertiesListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Int, position: Int) = with(binding) {

            propertyTV.text = "$3,995"
            areaTV.text = "221 Douglas"
            propertyLocationTV.text = "Staten Island, New York"
            propertyIV.setImageResource(R.drawable.ic_image)

            // ✅ Click listener
            root.setOnClickListener {
                onItemClick(position)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemComingSoonPropertiesListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), position)
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Int>() {
            override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean =
                oldItem == newItem

            override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean =
                oldItem == newItem
        }
    }
}
package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemYourPropertyListBinding

class YourPropertiesAdapter :
    ListAdapter<Int, YourPropertiesAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemYourPropertyListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind()
    }

    override fun getItemCount(): Int = 4

    class ViewHolder(private val binding: ItemYourPropertyListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            propertyPriceTV.text = "$5,899"
            propertyNameTV.text = "Luxury Penthouse"
            areaTV.text = "3200 sq. ft"
            locationTV.text = "Manhattan, New York"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean =
            oldItem == newItem
    }
}
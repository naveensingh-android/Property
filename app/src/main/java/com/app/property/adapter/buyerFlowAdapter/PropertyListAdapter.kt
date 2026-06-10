package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemAirbnbPropertyBinding
import com.app.property.ui.activities.buyerFlow.PropertyModel

class PropertyListAdapter(
    private val onItemClicked: (PropertyModel) -> Unit
) : ListAdapter<PropertyModel, PropertyListAdapter.PropertyViewHolder>(PropertyDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val binding = ItemAirbnbPropertyBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PropertyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PropertyViewHolder(
        private val binding: ItemAirbnbPropertyBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(property: PropertyModel) = with(binding) {
            propertySizeTV.text = property.size
            propertyTitleTV.text = property.title
            propertyLocationTV.text = property.location
            propertyPriceTV.text = property.price

            mainPropertyIV.setImageResource(property.mainImageRes)
            secondaryPropertyIV.setImageResource(property.secondaryImageRes)

            root.setOnClickListener {
                onItemClicked(property)
            }
        }
    }

    class PropertyDiffCallback : DiffUtil.ItemCallback<PropertyModel>() {
        override fun areItemsTheSame(oldItem: PropertyModel, newItem: PropertyModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PropertyModel, newItem: PropertyModel): Boolean {
            return oldItem == newItem
        }
    }
}
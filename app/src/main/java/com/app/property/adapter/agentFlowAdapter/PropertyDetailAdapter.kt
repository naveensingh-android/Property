package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemPropertyDetailListBinding

class PropertyDetailAdapter :
    RecyclerView.Adapter<PropertyDetailAdapter.ViewHolder>() {
    private val titles = listOf(
        "Property Type:",
        "Bedrooms:",
        "Bathrooms:",
        "Area:",
        "Parking:",
        "Furnished:"
    )

    private val values = listOf(
        "Villa",
        "4",
        "3",
        "2500 sqft",
        "2 Cars",
        "Yes"
    )

    inner class ViewHolder(
        private val binding: ItemPropertyDetailListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) = with(binding) {

            propertyTypeTV.text = titles[position]
            villaTV.text = values[position]

            val iconRes = when (position) {
                0 -> R.drawable.ic_property_type
                else -> R.drawable.ic_property_type
            }

            propertyTypeIV.setImageResource(iconRes)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPropertyDetailListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = 6
}
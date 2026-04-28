package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemPropertyTypeListBinding

class PropertyTypeAdapter :
    RecyclerView.Adapter<PropertyTypeAdapter.PropertyTypeViewHolder>() {

    private val propertyTypes = listOf(
        "House",
        "Condo",
        "Townhouse",
        "Co-op",
        "Multi-Family",
        "Land",
        "Other Types"
    )

    private var selectedPosition = 0

    inner class PropertyTypeViewHolder(
        val binding: ItemPropertyTypeListBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyTypeViewHolder {

        val binding = ItemPropertyTypeListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return PropertyTypeViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return propertyTypes.size
    }

    override fun onBindViewHolder(holder: PropertyTypeViewHolder, position: Int) {

        val item = propertyTypes[position]

        with(holder.binding) {

            PropertyTypeTV.text = item

            PropertyTypeTV.isSelected = selectedPosition == position

            root.setOnClickListener {

                val previous = selectedPosition
                selectedPosition = position

                notifyItemChanged(previous)
                notifyItemChanged(position)
            }
        }
    }
}
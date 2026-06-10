package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.PropertyModel
import com.app.property.databinding.ItemAgentListedPropertiesBinding

class PropertyBuyerAdapter(private val propertyList: List<PropertyModel>) :
    RecyclerView.Adapter<PropertyBuyerAdapter.PropertyViewHolder>() {

    class PropertyViewHolder(val binding: ItemAgentListedPropertiesBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val binding = ItemAgentListedPropertiesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PropertyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        val item = propertyList[position]
        with(holder.binding) {
            ivProperty.setImageResource(item.imageRes)
            tvPrice.text = item.price
            tvTitle.text = item.title
            tvSize.text = item.size
            tvLocation.text = item.location
        }
    }

    override fun getItemCount(): Int = propertyList.size
}
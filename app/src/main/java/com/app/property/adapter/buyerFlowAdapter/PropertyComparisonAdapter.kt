package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.PropertyComparison
import com.app.property.databinding.ItemPropertyComparisonBinding

class PropertyComparisonAdapter(
    private val propertyList: MutableList<PropertyComparison>,
    private val onItemSelected: (PropertyComparison) -> Unit
) : RecyclerView.Adapter<PropertyComparisonAdapter.PropertyViewHolder>() {

    inner class PropertyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val binding = ItemPropertyComparisonBinding.bind(itemView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_property_comparison, parent, false)
        return PropertyViewHolder(view)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        val item = propertyList[position]
        with(holder.binding) {
            propertyPriceTV.text = item.priceRange
            propertyNameTV.text = item.name
            areaTV.text = item.area
            locationTV.text = item.location

            imageView2.setImageResource(
                if (item.isSelected) R.drawable.ic_property_check_checkbox
                else R.drawable.ic_property_uncheck_checkbox
            )

            holder.itemView.setOnClickListener {
                item.isSelected = !item.isSelected
                notifyItemChanged(position)
                onItemSelected(item)
            }
        }
    }

    override fun getItemCount() = propertyList.size
}
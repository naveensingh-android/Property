package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.LuxuryProperty
import com.app.property.databinding.ItemLuxuryBinding

class LuxuryAdapter(
    private val list: List<LuxuryProperty>,
    private val onItemClick: (LuxuryProperty) -> Unit
) : RecyclerView.Adapter<LuxuryAdapter.LuxuryViewHolder>() {

    class LuxuryViewHolder(val binding: ItemLuxuryBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LuxuryViewHolder {
        val binding = ItemLuxuryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return LuxuryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LuxuryViewHolder, position: Int) {
        val property = list[position]

        holder.binding.apply {
            luxuryIV.setImageResource(property.imageRes)
            propertyTypeTV.text = property.type
            locationTV.text = property.location
            priceTV.text = property.price
        }

        holder.itemView.setOnClickListener {
            onItemClick(property)
        }
    }

    override fun getItemCount(): Int = list.size
}
package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemNearbyPropertiesListBinding

class NearByPropertyAdapter(
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<NearByPropertyAdapter.ViewHolder>() {

    inner class ViewHolder(
        private val binding: ItemNearbyPropertiesListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) = with(binding) {

            forSellTV.text = "For Sale"
            squareTV.text = "2400 sq. ft"
            propertyNameTV.text = "Modern Loft"
            propertyLocationTV.text = "Brooklyn, New York"
            propertyPriceTV.text = "$3,750"
            propertyIV.setImageResource(R.drawable.ic_property_im)

            // ✅ Handle click
            root.setOnClickListener {
                onItemClick(position)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNearbyPropertiesListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = 4
}
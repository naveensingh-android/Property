package com.app.property.adapter.buyerFlowAdapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.AmenitiesAdapter
import com.app.property.databinding.ItemPropertiesComparisonFullViewListBinding
import com.app.property.utils.GridVerticalDividerItemDecoration

class PropertiesComparisonFullViewAdapter :
    ListAdapter<Int, PropertiesComparisonFullViewAdapter.ComparisonViewHolder>(
        PropertyComparisonDiffCallback
    ) {

    private val expandedItems = mutableSetOf<Int>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComparisonViewHolder {
        val binding = ItemPropertiesComparisonFullViewListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ComparisonViewHolder(binding, ::toggleItem)
    }

    override fun onBindViewHolder(holder: ComparisonViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, expandedItems.contains(item))
    }

    private fun toggleItem(item: Int) {
        if (expandedItems.contains(item)) {
            expandedItems.remove(item)
        } else {
            expandedItems.add(item)
        }
        val position = currentList.indexOf(item)
        if (position != -1) {
            notifyItemChanged(position)
        }
    }

    class ComparisonViewHolder(
        private val binding: ItemPropertiesComparisonFullViewListBinding,
        private val onArrowClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val amenitiesAdapter = AmenitiesAdapter()

        init {
            binding.amenitiesRV.apply {
                layoutManager = GridLayoutManager(context, 2)
                adapter = amenitiesAdapter
                isNestedScrollingEnabled = false

                // Safely convert 1dp thickness to actual pixels
                val thicknessInPx = (context.resources.displayMetrics.density * 1).toInt()

                // Add the custom vertical line decoration
                addItemDecoration(
                    GridVerticalDividerItemDecoration(
                        color = Color.parseColor("#EFEFEF"),
                        widthInPx = thicknessInPx
                    )
                )
            }
        }

        fun bind(item: Int, isExpanded: Boolean) = with(binding) {
            propertyNameTV.text = "The Brooklyn Arc"
            locationTV.text = "Brooklyn, New York"
            priceRangeTV.text = "\$680K - \$750K"
            priceTV.text = "\$5,899"
            totalAreaTV.text = "12,000 sq. ft"

            detailsContainerLL.visibility = if (isExpanded) View.VISIBLE else View.GONE
            arrowIV.rotation = if (isExpanded) 180f else 0f

            arrowIV.setOnClickListener {
                onArrowClick(item)
            }

            if (isExpanded) {
                val dummyAmenities = listOf(
                    "Pool" to R.drawable.ic_dummy_location,
                    "Private garden" to R.drawable.ic_dummy_location,
                    "Parking" to R.drawable.ic_dummy_location,
                    "Built in wardrobes" to R.drawable.ic_dummy_location,
                    "Furnished" to R.drawable.ic_dummy_location,
                    "Kitchen Appliances" to R.drawable.ic_dummy_location,
                    "Central AC" to R.drawable.ic_dummy_location,
                    "Zen Area" to R.drawable.ic_dummy_location,
                    "Balcony" to R.drawable.ic_dummy_location,
                    "Gym Area" to R.drawable.ic_dummy_location
                )
                amenitiesAdapter.submitList(dummyAmenities)
            }
        }
    }

    private object PropertyComparisonDiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
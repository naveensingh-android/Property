package com.app.property.adapter.agentFlowAdapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemPropertyThumbnailBinding


// Data model placed here for convenience
data class PropertyImage(
    val id: Int,
    val imageRes: Int,
    var isSelected: Boolean = false
)

class ThumbnailAdapter(private val onImageClick: (Int, Int) -> Unit) :
    ListAdapter<PropertyImage, ThumbnailAdapter.ViewHolder>(DiffCallback) {

    // Hardcoded internal data
    private val internalList = mutableListOf(
        PropertyImage(1, R.drawable.ic_map_dummy_img, true), // Replace with your actual drawables
        PropertyImage(2, R.drawable.ic_map_dummy_img),
        PropertyImage(3, R.drawable.ic_map_dummy_img),
        PropertyImage(4, R.drawable.ic_map_dummy_img),
        PropertyImage(5, R.drawable.ic_map_dummy_img)
    )

    init {
        submitList(internalList)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPropertyThumbnailBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)

        holder.binding.propertyThumbIV.setImageResource(item.imageRes)

        // Selected State: Teal Border
        if (item.isSelected) {
            holder.binding.cardContainer.strokeWidth = 6 // Value in pixels
        } else {
            holder.binding.cardContainer.strokeWidth = 0
        }

        holder.binding.root.setOnClickListener {
            updateSelection(position)
            onImageClick(item.imageRes, position + 1)
        }
    }

    private fun updateSelection(position: Int) {
        val newList = internalList.mapIndexed { index, item ->
            item.copy(isSelected = index == position)
        }
        internalList.clear()
        internalList.addAll(newList)
        submitList(newList)
    }

    class ViewHolder(val binding: ItemPropertyThumbnailBinding) : RecyclerView.ViewHolder(binding.root)

    object DiffCallback : DiffUtil.ItemCallback<PropertyImage>() {
        override fun areItemsTheSame(oldItem: PropertyImage, newItem: PropertyImage) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: PropertyImage, newItem: PropertyImage) = oldItem == newItem
    }
}
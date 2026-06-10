package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemYourListedPropertiesListBinding
import com.google.android.material.shape.CornerFamily

class YourListedPropertyAdapter(
    private val onItemClick: (Int) -> Unit,
    private val onDeleteClick: (Int) -> Unit
) : ListAdapter<Int, YourListedPropertyAdapter.PropertyViewHolder>(DiffCallback) {

    private var swipedPosition: Int = -1

    init {
        submitList((0..3).toList())
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val binding = ItemYourListedPropertiesListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PropertyViewHolder(binding, onItemClick, onDeleteClick)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, position == swipedPosition)
    }

    fun getSwipedPosition(): Int = swipedPosition

    fun setSwipedItem(position: Int) {
        if (swipedPosition == position) return

        val previousSwiped = swipedPosition
        swipedPosition = position

        if (previousSwiped != -1) {
            notifyItemChanged(previousSwiped)
        }
    }

    fun closeAnySwipedItem() {
        if (swipedPosition != -1) {
            val previous = swipedPosition
            swipedPosition = -1
            notifyItemChanged(previous)
        }
    }

    fun removeItem(item: Int) {
        val currentList = currentList.toMutableList()
        val index = currentList.indexOf(item)
        if (index != -1) {
            currentList.removeAt(index)
            swipedPosition = -1
            submitList(currentList)
        }
    }

    class PropertyViewHolder(
        private val binding: ItemYourListedPropertiesListBinding,
        private val onItemClick: (Int) -> Unit,
        private val onDeleteClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Int, isSwiped: Boolean) = with(binding) {
            // Safely fall back to a programmatic default if the sdp identifier compilation fails
            val resId = root.context.resources.getIdentifier("_15sdp", "dimen", root.context.packageName)
            val defaultRadius = if (resId != 0) root.context.resources.getDimension(resId) else foregroundCard.radius

            if (isSwiped) {
                binding.root.post {
                    foregroundCard.translationX = -binding.root.width * 0.28f
                }
                // Flatten the right side using the correct Material API method names
                foregroundCard.shapeAppearanceModel = foregroundCard.shapeAppearanceModel
                    .toBuilder()
                    .setTopLeftCorner(CornerFamily.ROUNDED, defaultRadius)
                    .setBottomLeftCorner(CornerFamily.ROUNDED, defaultRadius)
                    .setTopRightCorner(CornerFamily.ROUNDED, 0f)
                    .setBottomRightCorner(CornerFamily.ROUNDED, 0f)
                    .build()
            } else {
                foregroundCard.translationX = 0f
                // Keep all edges rounded uniformly when resting
                foregroundCard.shapeAppearanceModel = foregroundCard.shapeAppearanceModel
                    .toBuilder()
                    .setAllCorners(CornerFamily.ROUNDED, defaultRadius)
                    .build()
            }

            foregroundCard.setOnClickListener {
                onItemClick(item)
            }

            deleteBackgroundLayout.setOnClickListener {
                onDeleteClick(item)
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
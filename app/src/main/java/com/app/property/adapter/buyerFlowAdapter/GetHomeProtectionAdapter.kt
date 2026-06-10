package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemProtectionCoverOptionBinding

class CoversSelectionAdapter : ListAdapter<Int, CoversSelectionAdapter.ViewHolder>(DiffCallback) {

    private val coverTitles = listOf(
        "Home Structure",
        "Household Items",
        "Home Loan Protection",
        "Insurance For Loan",
        "Jewellery & Valuables"
    )

    private var selectedPosition = 0

    override fun getItemCount(): Int = 4

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProtectionCoverOptionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(position)
    }

    inner class ViewHolder(private val binding: ItemProtectionCoverOptionBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            if (position < coverTitles.size) {
                binding.textTitle.text = coverTitles[position]
            } else {
                binding.textTitle.text = "Cover Options"
            }

            if (selectedPosition == position) {
                binding.selectionIcon.setImageResource(R.drawable.ic_circle_selected)
            } else {
                binding.selectionIcon.setImageResource(R.drawable.ic_circle_unselected)
            }

            binding.rootLayout.setOnClickListener {
                if (selectedPosition != adapterPosition) {
                    val previousSelected = selectedPosition
                    selectedPosition = adapterPosition

                    notifyItemChanged(previousSelected)
                    notifyItemChanged(selectedPosition)
                }
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
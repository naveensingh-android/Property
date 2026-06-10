package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemPostPurchaseDataListBinding

class PostPurchaseDataAdapter(
    private val onItemClick: (String) -> Unit // Add this callback
) : ListAdapter<String, PostPurchaseDataAdapter.DataViewHolder>(DataDiffCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val binding = ItemPostPurchaseDataListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DataViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class DataViewHolder(
        private val binding: ItemPostPurchaseDataListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(descriptionText: String) {
            binding.QuotationTitleTV.text = "Quotation Received"
            binding.quotationDescriptionTV.text = descriptionText

            binding.root.setOnClickListener {
                onItemClick(descriptionText)
            }
            binding.menuOptionsIV.setOnClickListener {
            }
        }
    }

    class DataDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}
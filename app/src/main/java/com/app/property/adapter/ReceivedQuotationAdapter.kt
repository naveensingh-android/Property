package com.app.property.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemReceivedQuotationListBinding

class ReceivedQuotationAdapter :
    ListAdapter<Int, ReceivedQuotationAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(val binding: ItemReceivedQuotationListBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding = ItemReceivedQuotationListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = with(holder.binding) {

        nameTV.text = "Michael Brown"
        amountTV.text = "Quotation Amount : $25"
        descTV.text = "clean filters, and fix the cooling issue. Gas refill if needed."

        chatBtn.setOnClickListener {

        }

    }

    class DiffCallback : DiffUtil.ItemCallback<Int>() {

        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean {
            return oldItem == newItem
        }
    }
}
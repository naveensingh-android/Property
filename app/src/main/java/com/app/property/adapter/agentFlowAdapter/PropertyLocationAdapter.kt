package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.PropertyItem
import com.app.property.databinding.ItemLocationCardListBinding

class PropertyLocationAdapter(
    private val onItemClick: (PropertyItem) -> Unit,
    private val onSendQuotationClick: (PropertyItem) -> Unit
) : ListAdapter<PropertyItem, PropertyLocationAdapter.ViewHolder>(PropertyDiffCallback()) {

    // Retaining your tab filter logic, if needed globally across tabs
    private var showActions: Boolean = true

    fun setActionVisibility(visible: Boolean) {
        this.showActions = visible
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLocationCardListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemLocationCardListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PropertyItem) {
            binding.apply {
                propertyNameTV.text = item.name
                propertyLocTV.text = item.location

                // Condition 1: Check your tab filter (showActions)
                // Condition 2: Check individual item status (item.isSold)
                if (showActions) {
                    soldTV.visibility = if (item.isSold) View.VISIBLE else View.GONE
                    sendQuotationTV.visibility = if (item.isSold) View.VISIBLE else View.GONE
                } else {
                    soldTV.visibility = View.GONE
                    sendQuotationTV.visibility = View.GONE
                }

                root.setOnClickListener {
                    onItemClick(item)
                }

                sendQuotationTV.setOnClickListener {
                    onSendQuotationClick(item)
                }
            }
        }
    }

    class PropertyDiffCallback : DiffUtil.ItemCallback<PropertyItem>() {
        override fun areItemsTheSame(oldItem: PropertyItem, newItem: PropertyItem): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PropertyItem, newItem: PropertyItem): Boolean =
            oldItem == newItem
    }
}
package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemLocationCardListBinding

class PropertyLocationAdapter(
    private val onItemClick: (String) -> Unit,
    private val onSendQuotationClick: (String) -> Unit
) : ListAdapter<String, PropertyLocationAdapter.ViewHolder>(PropertyDiffCallback()) {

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

        fun bind(propertyName: String) {
            binding.apply {
                propertyNameTV.text = propertyName
                propertyLocTV.text = "Newark, New Jersey"

                val visibility = if (showActions) View.VISIBLE else View.GONE
                soldTV.visibility = visibility
                sendQuotationTV.visibility = visibility

                root.setOnClickListener {
                    onItemClick(propertyName)
                }

                sendQuotationTV.setOnClickListener {
                    onSendQuotationClick(propertyName)
                }
            }
        }
    }

    class PropertyDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
    }
}
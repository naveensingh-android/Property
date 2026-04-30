package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.ClientThriveModel
import com.app.property.databinding.ItemClientThriveListBinding

class ClientThriveAdapter(
    private val onItemClick: (ClientThriveModel) -> Unit
) : ListAdapter<ClientThriveModel, ClientThriveAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(
        private val binding: ItemClientThriveListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ClientThriveModel) = with(binding) {
            CategoryNameTV.text = item.title
            updateSelectionStyle(item.isSelected)

            CategoryNameTV.setOnClickListener {
                onItemClick(item)
            }
        }

        fun updateSelectionStyle(isSelected: Boolean) = with(binding) {
            if (isSelected) {
                CategoryNameTV.setBackgroundResource(R.drawable.bg_light_sky)
                CategoryNameTV.setTextColor(root.context.getColor(R.color.white))
            } else {
                CategoryNameTV.setBackgroundResource(R.drawable.bg_white_rounded)
                CategoryNameTV.setTextColor(root.context.getColor(R.color.black))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemClientThriveListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: MutableList<Any>) {
        if (payloads.isNotEmpty()) {
            val item = getItem(position)
            holder.updateSelectionStyle(item.isSelected)
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ClientThriveModel>() {
        override fun areItemsTheSame(
            oldItem: ClientThriveModel,
            newItem: ClientThriveModel
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: ClientThriveModel,
            newItem: ClientThriveModel
        ): Boolean = oldItem == newItem

        override fun getChangePayload(oldItem: ClientThriveModel, newItem: ClientThriveModel): Any? {
            return if (oldItem.isSelected != newItem.isSelected) true else null
        }
    }
}
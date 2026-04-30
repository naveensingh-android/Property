package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemBuildingInformationListBinding

class BuildingInformationAdapter : ListAdapter<Pair<String, String>, BuildingInformationAdapter.ViewHolder>(DiffCallback()) {

    private val iconMap = mapOf(
        "Stories" to R.drawable.ic_stories,
        "Year Built" to R.drawable.ic_calendar
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBuildingInformationListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemBuildingInformationListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Pair<String, String>) = with(binding) {
            detailLabel.text = item.first
            detailValue.text = item.second

            // Fallback icon if key doesn't match
            val iconRes = iconMap[item.first] ?: R.drawable.ic_stories
            detailIcon.setImageResource(iconRes)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Pair<String, String>>() {
        override fun areItemsTheSame(oldItem: Pair<String, String>, newItem: Pair<String, String>) =
            oldItem.first == newItem.first

        override fun areContentsTheSame(oldItem: Pair<String, String>, newItem: Pair<String, String>) =
            oldItem == newItem
    }
}
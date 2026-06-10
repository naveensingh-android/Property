package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemSettingMenuBinding
import com.app.property.dataModel.SettingsItem

class SettingsAdapter(
    private val items: List<SettingsItem>,
    private val onClick: (position: Int, item: SettingsItem) -> Unit
) : RecyclerView.Adapter<SettingsAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemSettingMenuBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSettingMenuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.titleTV.text = item.title
        holder.binding.iconIV.setImageResource(item.iconRes)

        holder.binding.root.setOnClickListener {
            onClick(position, item)
        }
    }

    override fun getItemCount() = items.size
}
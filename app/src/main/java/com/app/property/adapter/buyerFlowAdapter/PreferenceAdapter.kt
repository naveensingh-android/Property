package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.PreferenceModel
import com.app.property.databinding.ItemNotificationPreferencesBinding

class PreferencesAdapter(
    private val items: List<PreferenceModel>,
    private val onToggle: (PreferenceModel, Boolean) -> Unit
) : RecyclerView.Adapter<PreferencesAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemNotificationPreferencesBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNotificationPreferencesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.binding.preferencesTV.text = item.title

        // Set switch state
        updateSwitchUI(holder, item.isEnabled)

        holder.binding.switchIV.setOnClickListener {
            item.isEnabled = !item.isEnabled
            updateSwitchUI(holder, item.isEnabled)
            onToggle(item, item.isEnabled)
        }
    }

    private fun updateSwitchUI(holder: ViewHolder, isEnabled: Boolean) {
        val resId = if (isEnabled) R.drawable.ic_switch_toggle_on else R.drawable.ic_switch_toggle_off
        holder.binding.switchIV.setImageResource(resId)
    }

    override fun getItemCount() = items.size
}
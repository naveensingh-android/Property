package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemLocationTabsListBinding

class LocationTabsAdapter(
    private val list: MutableList<LocationTab>,
    private val onTabSelected: (Int) -> Unit
) : RecyclerView.Adapter<LocationTabsAdapter.TabViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TabViewHolder {
        val binding = ItemLocationTabsListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TabViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TabViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

    inner class TabViewHolder(private val binding: ItemLocationTabsListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(tab: LocationTab) {

            binding.tabNameTV.text = tab.name

            if (tab.isSelected) {
                binding.tabNameTV.setBackgroundResource(R.drawable.tab_selected)
                binding.tabNameTV.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.white)
                )
            } else {
                binding.tabNameTV.setBackgroundResource(R.drawable.unselected_bg)
                binding.tabNameTV.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.black)
                )
            }

            binding.root.setOnClickListener {
                onTabSelected(adapterPosition)
            }
        }
    }
}

data class LocationDetail( val id: Int, val name: String, val category: String, val distance: String )
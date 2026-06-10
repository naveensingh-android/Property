package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.RecentlyViewedModel
import com.app.property.databinding.ItemRecentlyViewedBinding

class RecentlyViewedAdapter : ListAdapter<RecentlyViewedModel, RecentlyViewedAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecentlyViewedBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemRecentlyViewedBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: RecentlyViewedModel) {
            binding.tvName.text = item.name

            binding.imgProfile.setImageResource(item.imageResId)

            binding.btnRemove.setOnClickListener {
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<RecentlyViewedModel>() {
        override fun areItemsTheSame(old: RecentlyViewedModel, new: RecentlyViewedModel) = old.id == new.id
        override fun areContentsTheSame(old: RecentlyViewedModel, new: RecentlyViewedModel) = old == new
    }
}
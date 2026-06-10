package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.PostPurchaseTab
import com.app.property.databinding.ItemPostPurchaseTabsBinding

class PostPurchaseTabsAdapter(
    private val onTabSelected: (PostPurchaseTab) -> Unit
) : ListAdapter<PostPurchaseTab, PostPurchaseTabsAdapter.TabViewHolder>(TabDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TabViewHolder {
        val binding = ItemPostPurchaseTabsBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TabViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TabViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TabViewHolder(
        private val binding: ItemPostPurchaseTabsBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(tab: PostPurchaseTab) {
            val context = binding.root.context
            binding.tabTitleTV.text = tab.title

            if (tab.isSelected) {
                binding.tabTitleTV.setBackgroundResource(R.drawable.tab_selected)
                binding.tabTitleTV.setTextColor(ContextCompat.getColor(context, R.color.white))
            } else {
                binding.tabTitleTV.setBackgroundResource(R.drawable.unselected_tab)
                binding.tabTitleTV.setTextColor(ContextCompat.getColor(context, R.color.black))
            }

            binding.tabTitleTV.setOnClickListener {
                if (!tab.isSelected) {
                    onTabSelected(tab)
                }
            }
        }
    }

    class TabDiffCallback : DiffUtil.ItemCallback<PostPurchaseTab>() {
        override fun areItemsTheSame(oldItem: PostPurchaseTab, newItem: PostPurchaseTab): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PostPurchaseTab, newItem: PostPurchaseTab): Boolean {
            return oldItem == newItem
        }
    }
}

package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.RecentSearch
import com.app.property.databinding.ItemRecentSearchesBinding

class RecentSearchAdapter(
    private val list: List<RecentSearch>,
    private val onItemClick: (RecentSearch) -> Unit
) : RecyclerView.Adapter<RecentSearchAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemRecentSearchesBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecentSearchesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val search = list[position]

        holder.binding.searchTV.text = search.title

        holder.itemView.setOnClickListener {
            onItemClick(search)
        }
    }

    override fun getItemCount(): Int = list.size
}
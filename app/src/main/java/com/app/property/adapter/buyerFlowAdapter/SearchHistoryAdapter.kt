package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.SearchHistory
import com.app.property.databinding.ItemOldSearchesBinding

class SearchHistoryAdapter(
    private var searchList: List<SearchHistory>,
    private val onItemClicked: (SearchHistory) -> Unit
) : RecyclerView.Adapter<SearchHistoryAdapter.HistoryViewHolder>() {

    inner class HistoryViewHolder(val binding: ItemOldSearchesBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemOldSearchesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = searchList[position]

        with(holder.binding) {
            searchesTV.text = item.searchQuery

            root.setOnClickListener { onItemClicked(item) }
        }
    }

    override fun getItemCount(): Int = searchList.size

    fun updateData(newList: List<SearchHistory>) {
        this.searchList = newList
        notifyDataSetChanged()
    }
}
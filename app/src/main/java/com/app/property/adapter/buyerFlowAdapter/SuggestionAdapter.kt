package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.SuggestionModel
import com.app.property.databinding.ItemSuggestionBinding

class SuggestionAdapter(private val list: List<SuggestionModel>) :
    RecyclerView.Adapter<SuggestionAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemSuggestionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSuggestionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.suggestionTV.text = item.title
    }

    override fun getItemCount(): Int = list.size
}
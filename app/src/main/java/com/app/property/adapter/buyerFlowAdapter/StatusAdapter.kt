package com.app.property.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.statusModel
import com.app.property.databinding.ItemStatusBinding

class StatusAdapter(private val list: List<statusModel>) : RecyclerView.Adapter<StatusAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemStatusBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStatusBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.searchTV.text = item.title
    }

    override fun getItemCount(): Int = list.size
}
package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.countModel
import com.app.property.databinding.ItemCountBinding

class CountAdapter(private val list: List<countModel>) : RecyclerView.Adapter<CountAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCountBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCountBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.countTV.text = item.countValue
    }

    override fun getItemCount(): Int = list.size
}
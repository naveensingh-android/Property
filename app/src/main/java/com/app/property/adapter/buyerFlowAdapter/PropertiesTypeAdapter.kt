package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.PropertyType
import com.app.property.databinding.ItemLayoutBinding

class PropertiesTypeAdapter(private val list: List<PropertyType>) :
    RecyclerView.Adapter<PropertiesTypeAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemLayoutBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.textView.text = item.title
        holder.binding.imageView.setImageResource(item.iconResId)
    }

    override fun getItemCount() = list.size
}
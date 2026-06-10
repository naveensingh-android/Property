package com.app.property.adapter.buyerFlowAdapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.PropertyImage
import com.app.property.dataModel.PropertyImage1
import com.app.property.databinding.ItemPropertyOverviewBinding

class InnerImageAdapter1(private val imageList: List<PropertyImage1>) :
    RecyclerView.Adapter<InnerImageAdapter1.ViewHolder>() {

    inner class ViewHolder(val binding: ItemPropertyOverviewBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPropertyOverviewBinding.inflate(
            LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = imageList[position]
        holder.binding.innerIV.setImageResource(item.imageRes)
    }

    override fun getItemCount(): Int = imageList.size
}
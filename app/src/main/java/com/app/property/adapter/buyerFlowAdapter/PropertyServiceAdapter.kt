package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.PropertyService
import com.app.property.databinding.ItemPropertyServiceBinding



class PropertyServiceAdapter(
    private val serviceList: List<PropertyService>,
    private val onItemClick: (PropertyService) -> Unit
) : RecyclerView.Adapter<PropertyServiceAdapter.ServiceViewHolder>() {

    class ServiceViewHolder(val binding: ItemPropertyServiceBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val binding = ItemPropertyServiceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ServiceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        val item = serviceList[position]

        holder.binding.apply {
            serviceIV.setImageResource(item.imageRes)
            serviceType.text = item.serviceName

            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun getItemCount(): Int = serviceList.size
}
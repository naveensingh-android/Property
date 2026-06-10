package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.AmenitiesModel
import com.app.property.databinding.ItemAmenityBinding

class AmenitieAdapter(
    private val amenityList: List<AmenitiesModel>,
    private val onItemClick: (AmenitiesModel) -> Unit
) : RecyclerView.Adapter<AmenitieAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemAmenityBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAmenityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = amenityList[position]

        holder.binding.tvAmenityName.text = item.name

        val icon = if (item.isChecked) R.drawable.ic_checkbox_blue else R.drawable.ic_grey_checkbox
        holder.binding.checkboxAmenity.setImageResource(icon)

        holder.itemView.setOnClickListener {
            item.isChecked = !item.isChecked
            notifyItemChanged(position)
            onItemClick(item)
        }
    }

    override fun getItemCount() = amenityList.size
}
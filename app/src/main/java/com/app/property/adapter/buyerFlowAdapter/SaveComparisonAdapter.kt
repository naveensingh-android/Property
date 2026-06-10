package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.SaveComparisonModel
import com.app.property.databinding.ItemSaveComparisonPropertiesBinding

class SaveComparisonAdapter(
    private var itemList: List<SaveComparisonModel>,
    private val onDeleteClick: (SaveComparisonModel) -> Unit
) : RecyclerView.Adapter<SaveComparisonAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemSaveComparisonPropertiesBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSaveComparisonPropertiesBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = itemList[position]

        holder.binding.tvTitle.text = item.title
        holder.binding.tvLocation.text = item.location
        holder.binding.imgThumbnail.setImageResource(item.imageRes)

        holder.binding.btnRemove.setOnClickListener {
            onDeleteClick(item)
        }
    }

    override fun getItemCount() = itemList.size
}
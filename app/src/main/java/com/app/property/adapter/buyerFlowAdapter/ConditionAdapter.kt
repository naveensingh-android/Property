package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.ConditionModel
import com.app.property.databinding.ItemRatingTypeBinding

class ConditionAdapter(private val list: List<ConditionModel>) :
    RecyclerView.Adapter<ConditionAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemRatingTypeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRatingTypeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.apply {
            titleTV.text = item.title
            ratiNGbarTV.text = item.rating
            iconIV.setImageResource(item.iconRes)
        }
    }

    override fun getItemCount(): Int = list.size
}
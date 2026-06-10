package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.Professional
import com.app.property.databinding.ItemWorkBinding

class ProfessionalAdapter(
    private val professionList: List<Professional>,
    // 1. Pass a function that takes a Professional object and returns Unit
    private val onItemClick: (Professional) -> Unit
) : RecyclerView.Adapter<ProfessionalAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemWorkBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWorkBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = professionList[position]

        with(holder.binding) {
            personIV.setImageResource(item.imageResId)
            userRatingTV.text = item.rating
            professionNameTV.text = item.businessName

            // 2. Set the click listener on the root view
            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun getItemCount(): Int = professionList.size
}
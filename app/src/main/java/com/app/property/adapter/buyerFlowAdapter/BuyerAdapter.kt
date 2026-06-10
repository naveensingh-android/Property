package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.BuyerModel
import com.app.property.databinding.ItemConnectedBuyersBinding

class BuyerAdapter(private val buyerList: List<BuyerModel>) :
    RecyclerView.Adapter<BuyerAdapter.BuyerViewHolder>() {

    class BuyerViewHolder(val binding: ItemConnectedBuyersBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuyerViewHolder {
        val binding = ItemConnectedBuyersBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BuyerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BuyerViewHolder, position: Int) {
        val buyer = buyerList[position]
        with(holder.binding) {
            tvProfileName.text = buyer.name
            ivProfileJordan.setImageResource(buyer.imageRes)
        }
    }

    override fun getItemCount(): Int = buyerList.size
}
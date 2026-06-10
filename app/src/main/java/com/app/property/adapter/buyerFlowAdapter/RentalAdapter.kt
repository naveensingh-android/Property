package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.RentalModel
import com.app.property.databinding.ItemRentalPolicyListBinding

class RentalAdapter(private val policyList: List<RentalModel>) :
    RecyclerView.Adapter<RentalAdapter.RentalViewHolder>() {

    class RentalViewHolder(val binding: ItemRentalPolicyListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RentalViewHolder {
        val binding = ItemRentalPolicyListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RentalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RentalViewHolder, position: Int) {
        holder.binding.policyTV.text = policyList[position].policyText
    }

    override fun getItemCount() = policyList.size
}
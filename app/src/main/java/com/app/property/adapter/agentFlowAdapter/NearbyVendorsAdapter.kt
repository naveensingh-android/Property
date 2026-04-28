package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemNearbyVendorsListBinding

class NearbyVendorsAdapter : ListAdapter<Unit, NearbyVendorsAdapter.VendorViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VendorViewHolder {
        val binding = ItemNearbyVendorsListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VendorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VendorViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = 4

    class VendorViewHolder(private val binding: ItemNearbyVendorsListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            when (position) {
                0 -> {
                    binding.vendorNameTV.text = "Isabella Wilson"
                    binding.vendorLocationTV.text = "Manhattan, New York"
                    binding.vendorIV.setImageResource(R.drawable.dummy_profile)
                }
                1 -> {
                    binding.vendorNameTV.text = "David Black"
                    binding.vendorLocationTV.text = "Manhattan, New York"
                    binding.vendorIV.setImageResource(R.drawable.dummy_profile)
                }
                else -> {
                    binding.vendorNameTV.text = "Vendor Name"
                    binding.vendorLocationTV.text = "Location, City"
                }
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Unit>() {
        override fun areItemsTheSame(oldItem: Unit, newItem: Unit): Boolean = true
        override fun areContentsTheSame(oldItem: Unit, newItem: Unit): Boolean = true
    }
}
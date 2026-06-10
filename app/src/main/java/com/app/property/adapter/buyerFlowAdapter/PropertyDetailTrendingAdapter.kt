package com.app.property.adapter.buyerFlowAdapter



import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.PropertyTrendingListing
import com.app.property.databinding.ItemTrendingBinding

// 1. Add sharedPool to the constructor
class PropertyDetailTrendingAdapter(
    private val propertyList: List<PropertyTrendingListing>,
    private val sharedPool: RecyclerView.RecycledViewPool
) : RecyclerView.Adapter<PropertyDetailTrendingAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTrendingBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTrendingBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        // 2. Use the sharedPool passed from the Fragment
        binding.innerImageRV.setRecycledViewPool(sharedPool)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val property = propertyList[position]
        holder.binding.cityTV.text = property.city
        holder.binding.countryTV.text = property.country
        holder.binding.buyersCountTV.text = property.count

        holder.binding.sqFtTV.text = property.sqFt
        holder.binding.titleTV.text = property.title
        holder.binding.locationTV.text = property.location
        holder.binding.priceTV.text = property.price

        val innerAdapter = InnerImageAdapter1(property.images)
        holder.binding.innerImageRV.apply {
            layoutManager = LinearLayoutManager(
                holder.itemView.context, LinearLayoutManager.HORIZONTAL, false
            )
            adapter = innerAdapter
            setHasFixedSize(true)
        }
    }

    override fun getItemCount(): Int = propertyList.size
}
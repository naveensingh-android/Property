package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.AllFavouriteModel
import com.app.property.databinding.ItemFavouriteBinding

class AllFavouriteAdapter(
    private val favoriteList: List<AllFavouriteModel>,
    private val onItemClick: (AllFavouriteModel) -> Unit
) : RecyclerView.Adapter<AllFavouriteAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFavouriteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFavouriteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = favoriteList[position]

        holder.binding.favouriteTitleTV.text = item.title


        if (item.images.size >= 3) {
            holder.binding.imgTopLeft.setImageResource(item.images[0])
            holder.binding.imgBottomLeft.setImageResource(item.images[1])
            holder.binding.imgLarge.setImageResource(item.images[2])
        }

        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = favoriteList.size
}
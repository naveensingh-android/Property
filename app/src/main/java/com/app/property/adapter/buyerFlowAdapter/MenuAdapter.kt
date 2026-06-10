package com.app.property.adapter.buyerFlowAdapter


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.MenuModel
import com.app.property.databinding.ItemProfileItemsBinding


class MenuAdapter(
    private val menuList: List<MenuModel>,
    private val onItemClick: (MenuModel) -> Unit
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(val binding: ItemProfileItemsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = ItemProfileItemsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MenuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = menuList[position]

        holder.binding.apply {
            propertyTV.text = item.title
            propertyIV.setImageResource(item.iconRes)

            if (item.count != null) {
                numberTV.visibility = View.VISIBLE
                numberTV.text = item.count
            } else {
                numberTV.visibility = View.GONE
            }

            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun getItemCount(): Int = menuList.size
}
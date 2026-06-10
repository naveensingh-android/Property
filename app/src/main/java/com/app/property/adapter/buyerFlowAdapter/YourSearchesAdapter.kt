package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.YourSearchesModel
import com.app.property.databinding.ItemYourSearchesBinding
import com.daimajia.swipe.SwipeLayout
import com.daimajia.swipe.adapters.RecyclerSwipeAdapter

class YourSearchesAdapter(
    private val itemList: MutableList<YourSearchesModel>,
    private val onItemClick: (YourSearchesModel) -> Unit
) : RecyclerSwipeAdapter<YourSearchesAdapter.SearchViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val binding = ItemYourSearchesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SearchViewHolder(binding)
    }

    override fun onBindViewHolder(viewHolder: SearchViewHolder, position: Int) {
        val item = itemList[position]
        val binding = viewHolder.binding

        binding.imgProperty.setImageResource(item.imageUrl)
        binding.txtTitle.text = item.title
        binding.txtCount.text = "${item.propertyCount} Properties"

        binding.swipeLayout.showMode = SwipeLayout.ShowMode.PullOut

        binding.swipeLayout.addDrag(
            SwipeLayout.DragEdge.Right,
            binding.bottomWrapper
        )

        // Recycler Item Click
        binding.root.setOnClickListener {
            onItemClick(item)
        }

        binding.btnEdit.setOnClickListener {
            mItemManger.closeAllItems()
        }

        binding.btnDelete.setOnClickListener {
            val currentPos = viewHolder.bindingAdapterPosition

            if (currentPos != RecyclerView.NO_POSITION) {
                mItemManger.removeShownLayouts(binding.swipeLayout)
                itemList.removeAt(currentPos)
                notifyItemRemoved(currentPos)
                notifyItemRangeChanged(currentPos, itemList.size)
                mItemManger.closeAllItems()
            }
        }

        mItemManger.bindView(viewHolder.itemView, position)
    }

    override fun getItemCount(): Int = itemList.size

    override fun getSwipeLayoutResourceId(position: Int): Int {
        return R.id.swipe_layout
    }

    class SearchViewHolder(val binding: ItemYourSearchesBinding) :
        RecyclerView.ViewHolder(binding.root)
}
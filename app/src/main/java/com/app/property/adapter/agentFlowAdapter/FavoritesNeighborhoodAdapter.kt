package com.app.property.adapter.agentFlowAdapter

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.FavoritesNeighborhoodModel
import com.app.property.databinding.ItemAddFavoritesNeighborhoodItemListBinding

class FavoritesNeighborhoodAdapter(
    private val onRemoveClick: (FavoritesNeighborhoodModel) -> Unit,
    private val onNameChanged: (Int, String) -> Unit // ✅ Keep fragment data in sync
) : ListAdapter<FavoritesNeighborhoodModel, FavoritesNeighborhoodAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(
        private val binding: ItemAddFavoritesNeighborhoodItemListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private var textWatcher: TextWatcher? = null

        fun bind(item: FavoritesNeighborhoodModel) = with(binding) {
            // 1. Remove old watcher before setting text to prevent unwanted callbacks
            textWatcher?.let { favoritesNeighborhoodET.removeTextChangedListener(it) }

            favoritesNeighborhoodET.setText(item.name)

            cancelIV.setOnClickListener {
                onRemoveClick(item)
            }

            // 2. Create and add new watcher to sync text changes
            textWatcher = object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    val position = bindingAdapterPosition
                    if (position != RecyclerView.NO_POSITION) {
                        onNameChanged(position, s.toString())
                    }
                }
                override fun afterTextChanged(s: Editable?) {}
            }
            favoritesNeighborhoodET.addTextChangedListener(textWatcher)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAddFavoritesNeighborhoodItemListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<FavoritesNeighborhoodModel>() {
            override fun areItemsTheSame(
                oldItem: FavoritesNeighborhoodModel,
                newItem: FavoritesNeighborhoodModel
            ) = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: FavoritesNeighborhoodModel,
                newItem: FavoritesNeighborhoodModel
            ) = oldItem.name == newItem.name // Compare content strictly
        }
    }
}
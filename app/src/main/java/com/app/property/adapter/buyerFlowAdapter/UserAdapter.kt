package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.dataModel.UserModel
import com.app.property.databinding.ItemUserBinding

class UserAdapter(
    private val userList: List<UserModel>,
    private val onItemClick: (Int) -> Unit // Click callback
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]
        holder.binding.userName.text = user.name
        holder.binding.userImage.setImageResource(user.imageRes)

        holder.binding.circleIV.setImageResource(
            if (user.isSelected) R.drawable.ic_circle_selected
            else R.drawable.ic_circle_unselected
        )

        // Set click listener on the root layout
        holder.binding.root.setOnClickListener {
            onItemClick(position)
        }
    }

    override fun getItemCount() = userList.size
}
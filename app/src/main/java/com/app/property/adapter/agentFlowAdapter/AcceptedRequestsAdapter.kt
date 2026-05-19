package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemAcceptedListBinding

class AcceptedRequestsAdapter : RecyclerView.Adapter<AcceptedRequestsAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemAcceptedListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAcceptedListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // Buttons logic can be added here later
    }

    override fun getItemCount(): Int = 4
}
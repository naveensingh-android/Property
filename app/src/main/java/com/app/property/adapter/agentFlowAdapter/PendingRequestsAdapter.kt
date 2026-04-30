package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemPendingListBinding

class PendingRequestsAdapter : RecyclerView.Adapter<PendingRequestsAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemPendingListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPendingListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // Hardcoded data is already in XML, so nothing needed here for now
    }

    override fun getItemCount(): Int = 4
}
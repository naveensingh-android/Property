package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.AgentModel
import com.app.property.databinding.ItemAgentsBinding

class AgentAdapter(private val agentList: List<AgentModel>) :
    RecyclerView.Adapter<AgentAdapter.AgentViewHolder>() {

    class AgentViewHolder(val binding: ItemAgentsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AgentViewHolder {
        val binding = ItemAgentsBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AgentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AgentViewHolder, position: Int) {
        val agent = agentList[position]
        holder.binding.apply {
            tvAgentName.text = agent.name
            userRatingTV.text = agent.rating
            ivAgentProfile.setImageResource(agent.profileImage)
        }
    }

    override fun getItemCount(): Int = agentList.size
}
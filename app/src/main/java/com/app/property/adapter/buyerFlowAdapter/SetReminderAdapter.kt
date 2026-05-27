package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemSetReminderBinding

class SetReminderAdapter(
    private val onFrequencySelected: (String) -> Unit
) : ListAdapter<String, SetReminderAdapter.ReminderViewHolder>(ReminderDiffCallback()) {

    private val fixedFrequencies = listOf("Hour", "Daily", "Weekly", "Monthly" , "Yearly")
    private var selectedPosition = 0

    init {
        submitList(fixedFrequencies)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReminderViewHolder {
        val binding = ItemSetReminderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ReminderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReminderViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedPosition)
    }

    inner class ReminderViewHolder(
        private val binding: ItemSetReminderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(frequency: String, isSelected: Boolean) {
            binding.reminderTV.text = frequency

            if (isSelected) {
                binding.reminderTV.setTextColor(ContextCompat.getColor(itemView.context, R.color.white))
                binding.reminderTV.isSelected = true
            } else {
                binding.reminderTV.setTextColor(ContextCompat.getColor(itemView.context, R.color.black))
                binding.reminderTV.isSelected = false
            }

            binding.reminderTV.setOnClickListener {
                val currentPos = adapterPosition
                if (currentPos != RecyclerView.NO_POSITION && currentPos != selectedPosition) {
                    val previousSelected = selectedPosition
                    selectedPosition = currentPos

                    notifyItemChanged(previousSelected)
                    notifyItemChanged(selectedPosition)

                    onFrequencySelected(frequency)
                }
            }
        }
    }

    private class ReminderDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
    }
}
package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R // Make sure to import your app's R file
import com.app.property.databinding.ItemUtilityFinanceListBinding

class FinanceTaxAdapter : ListAdapter<Int, FinanceTaxAdapter.ViewHolder>(DiffCallback) {

    private val financeTitles = listOf(
        "Loan EMI",
        "Credit cards",
        "Tax / Service",
        "Recurring\ndeposit",
        "Insurance"
    )

    // Add the matching finance drawable resources here in the exact same order
    private val financeIcons = listOf(
        R.drawable.ic_electricity,
        R.drawable.ic_electricity,
        R.drawable.ic_electricity,
        R.drawable.ic_electricity,
        R.drawable.ic_electricity,
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemUtilityFinanceListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(position)
    }

    inner class ViewHolder(private val binding: ItemUtilityFinanceListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            if (position < financeTitles.size) {
                binding.textViewTitle.text = financeTitles[position]
                binding.imageViewIcon.setImageResource(financeIcons[position])
            } else {
                binding.textViewTitle.text = "Finance"
                binding.imageViewIcon.setImageResource(R.drawable.ic_electricity)
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Int>() {
        override fun areItemsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: Int, newItem: Int): Boolean = oldItem == newItem
    }
}
package com.app.property.adapter.buyerFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.dataModel.TourRequest
import com.app.property.databinding.ItemTourRequestBinding

class TourRequestAdapter(
    private var tourList: List<TourRequest>,
    private val onItemClicked: (TourRequest) -> Unit
) : RecyclerView.Adapter<TourRequestAdapter.TourViewHolder>() {

    inner class TourViewHolder(val binding: ItemTourRequestBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TourViewHolder {
        val binding = ItemTourRequestBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TourViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TourViewHolder, position: Int) {
        val item = tourList[position]

        with(holder.binding) {
            detailIV.setImageResource(item.propertyImageRes)
            personIV.setImageResource(item.personImageRes)

            addressDetailTV.text = item.propertyName
            stateIV.text = item.propertyLocation
            personNameTV.text = item.personName

            addressIV.text = "${item.personEmail} | ${item.personPhone}"

            dateTV.text = item.tourDate

            root.setOnClickListener { onItemClicked(item) }
        }
    }

    override fun getItemCount(): Int = tourList.size

    fun updateData(newList: List<TourRequest>) {
        this.tourList = newList
        notifyDataSetChanged()
    }
}
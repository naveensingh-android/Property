package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemAskVioLeftBinding
import com.app.property.databinding.ItemAskVioRightBinding

class AskVioAdapter(
    private val messages: List<AskVioDataModel>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val LEFT = 1
        private const val RIGHT = 2
    }

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].isSender) RIGHT else LEFT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == LEFT) {
            val binding = ItemAskVioLeftBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            LeftViewHolder(binding)
        } else {
            val binding = ItemAskVioRightBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            RightViewHolder(binding)
        }
    }

    override fun getItemCount() = messages.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messages[position]
        when (holder) {
            is LeftViewHolder -> holder.bind(message)
            is RightViewHolder -> holder.bind(message)
        }
    }

    class LeftViewHolder(
        private val binding: ItemAskVioLeftBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(msg: AskVioDataModel) {
            binding.msgTV.text = msg.message
        }
    }

    class RightViewHolder(
        private val binding: ItemAskVioRightBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(msg: AskVioDataModel) {
            binding.msgTV.text = msg.message
        }
    }
}

data class AskVioDataModel(
    val message: String,
    val isSender: Boolean
)
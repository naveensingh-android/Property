package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemChatLeftBinding
import com.app.property.databinding.ItemChatRightBinding


class ChatAdapter(
    private val messages: List<ChatMessage>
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
            val binding = ItemChatLeftBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            LeftViewHolder(binding)
        } else {
            val binding = ItemChatRightBinding.inflate(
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
        private val binding: ItemChatLeftBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(msg: ChatMessage) {
            binding.msgTV.text = msg.message
            binding.timeTV.text = msg.time
        }
    }

    class RightViewHolder(
        private val binding: ItemChatRightBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(msg: ChatMessage) {
            binding.msgTV.text = msg.message
            binding.timeTV.text = msg.time
        }
    }
}

data class ChatMessage(
    val message: String,
    val time: String,
    val isSender: Boolean
)
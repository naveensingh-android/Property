package com.app.property.adapter.agentFlowAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.databinding.ItemCommentChildBinding
import com.app.property.databinding.ItemCommentParentBinding

class AgentCommentsAdapter(
    private val onReplyClick: (CommentUIModel) -> Unit,
    private val onToggleExpandClick: (CommentUIModel) -> Unit
) : ListAdapter<CommentUIModel, RecyclerView.ViewHolder>(CommentDiffCallback()) {

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).parentId == null) CommentUIModel.TYPE_PARENT else CommentUIModel.TYPE_CHILD
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            CommentUIModel.TYPE_PARENT -> {
                ParentViewHolder(ItemCommentParentBinding.inflate(inflater, parent, false))
            }
            else -> {
                ChildViewHolder(ItemCommentChildBinding.inflate(inflater, parent, false))
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is ParentViewHolder -> holder.bind(item)
            is ChildViewHolder -> holder.bind(item)
        }
    }

    inner class ParentViewHolder(private val binding: ItemCommentParentBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: CommentUIModel) {
            binding.tvNameParent.text = item.userName
            binding.tvTimeParent.text = item.timeAgo
            binding.tvCommentParent.text = item.commentText

            // Toggle logic: If no replies, hide the button.
            // If expanded, show "Hide Reply". If collapsed, show "View Reply".
            if (item.childComments.isEmpty()) {
                binding.tvHideReplyBtn.visibility = View.GONE
            } else {
                binding.tvHideReplyBtn.visibility = View.VISIBLE
                binding.tvHideReplyBtn.text = if (item.isExpanded) "Hide Reply" else "View Reply"
            }

            binding.tvReplyBtn.setOnClickListener { onReplyClick(item) }
            binding.tvHideReplyBtn.setOnClickListener { onToggleExpandClick(item) }
        }
    }

    inner class ChildViewHolder(private val binding: ItemCommentChildBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: CommentUIModel) {
            binding.tvNameChild.text = item.userName
            binding.tvTimeChild.text = item.timeAgo
            binding.tvCommentChild.text = item.commentText
        }
    }

    class CommentDiffCallback : DiffUtil.ItemCallback<CommentUIModel>() {
        override fun areItemsTheSame(old: CommentUIModel, new: CommentUIModel) = old.id == new.id

        // Critical: areContentsTheSame must check isExpanded to trigger the text update from "View" to "Hide"
        override fun areContentsTheSame(old: CommentUIModel, new: CommentUIModel): Boolean {
            return old == new && old.isExpanded == new.isExpanded
        }
    }
}

data class CommentUIModel(
    val id: Int,
    val userName: String,
    val timeAgo: String,
    val commentText: String,
    val profileImage: Int,
    val parentId: Int? = null,
    var isExpanded: Boolean = false,
    var childComments: List<CommentUIModel> = emptyList()
) {
    companion object {
        const val TYPE_PARENT = 0
        const val TYPE_CHILD = 1
    }
}
package com.app.property.adapter.agentFlowAdapter

import android.graphics.Paint
import android.graphics.Typeface
import android.text.SpannableString
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextPaint
import android.text.style.ForegroundColorSpan
import android.text.style.MetricAffectingSpan
import android.text.style.TypefaceSpan
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.databinding.ItemAgentCommentListBinding

class AgentCommentAdapter : ListAdapter<Unit, AgentCommentAdapter.CommentViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentViewHolder {
        val binding = ItemAgentCommentListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CommentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CommentViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = 4

    class CommentViewHolder(private val binding: ItemAgentCommentListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            val context = binding.root.context

            // Load Custom Typefaces
            val mediumTypeface = ResourcesCompat.getFont(context, R.font.proxima_nova_medium)
            val regularTypeface = ResourcesCompat.getFont(context, R.font.proxima_nova_regular)

            val (name, comment) = when (position) {
                0 -> "Jordan M " to "Clients love the modern kitchen finish and balcony setup."
                1 -> "Nina P " to "Elevator access and building amenities are a huge plus."
                2 -> "Alex R " to "Good layout but suggest adding more staging in the living room for better vision."
                else -> "Agent Name " to "This is a placeholder for another agent comment."
            }

            val builder = SpannableStringBuilder()

            // 1. Style the Name (Black, Proxima Nova Medium)
            val nameSpannable = SpannableString(name)
            nameSpannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(context, R.color.black)),
                0, name.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            // Apply Medium Font
            mediumTypeface?.let {
                nameSpannable.setSpan(CustomTypefaceSpan(it), 0, name.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }

            // 2. Style the Comment (white_blue14 color, Proxima Nova Regular)
            val commentSpannable = SpannableString(comment)
            commentSpannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(context, R.color.white_blue14)),
                0, comment.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            // Apply Regular Font
            regularTypeface?.let {
                commentSpannable.setSpan(CustomTypefaceSpan(it), 0, comment.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }

            builder.append(nameSpannable).append(commentSpannable)
            binding.agentNameTV.text = builder
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Unit>() {
        override fun areItemsTheSame(oldItem: Unit, newItem: Unit): Boolean = true
        override fun areContentsTheSame(oldItem: Unit, newItem: Unit): Boolean = true
    }
}


class CustomTypefaceSpan(private val typeface: Typeface) : MetricAffectingSpan() {
    override fun updateDrawState(ds: TextPaint) = apply(ds)
    override fun updateMeasureState(paint: TextPaint) = apply(paint)

    private fun apply(paint: Paint) {
        paint.typeface = typeface
    }
}
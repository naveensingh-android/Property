package com.app.property.ui.activities

import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.ReceivedQuotationAdapter
import com.app.property.databinding.ActivityVendorDetailBinding

class VendorDetailActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityVendorDetailBinding.inflate(layoutInflater)
    }

    private val receivedQuotationAdapter by lazy {
        ReceivedQuotationAdapter()
    }

    // Define your full text source
    private val fullDescription = "AC hasn’t been cooling properly and it’s making a slight noise. It hasn’t been serviced in over a year. Please check the gas level, clean the filters, and do a full maintenance check-up to ensure it functions perfectly before peak summer hits."

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupDescription()
        setupRecyclerView()
        setupClicks()
    }

    private fun setupDescription() {
        val textView = binding.descriptionTV

        // 1. Temporarily set the full text to let the layout calculate total lines
        textView.text = fullDescription
        textView.movementMethod = LinkMovementMethod.getInstance()

        textView.post {
            // Check if text exceeds 3 lines
            if (textView.lineCount > 3) {
                // Display the collapsed state initially
                setCollapsedText()
            }
        }
    }

    private fun setCollapsedText() {
        val textView = binding.descriptionTV
        val layout = textView.layout ?: return

        // Get the end index of the 3rd line (index 2)
        val lineEndIndex = layout.getLineEnd(2)
        val suffix = "... Read More"

        // Calculate safe cut-off point so the suffix fits cleanly
        val maxTextLength = (lineEndIndex - suffix.length - 3).coerceAtLeast(0)
        val truncatedText = fullDescription.substring(0, maxTextLength)

        val builder = SpannableStringBuilder(truncatedText).append(suffix)

        val readMoreSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                setExpandedText()
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = false
                ds.color = ContextCompat.getColor(this@VendorDetailActivity, R.color.light_sky_color)
                ds.isFakeBoldText = true // Makes it look crisp like an interactive link
            }
        }

        // Apply span to "Read More" part only
        val start = builder.length - suffix.length
        builder.setSpan(readMoreSpan, start, builder.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        textView.maxLines = 3
        textView.text = builder
    }

    private fun setExpandedText() {
        val textView = binding.descriptionTV
        val suffix = " Read Less"

        val builder = SpannableStringBuilder(fullDescription).append(suffix)

        val readLessSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                setCollapsedText()
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = false
                ds.color = ContextCompat.getColor(this@VendorDetailActivity, R.color.light_sky_color)
                ds.isFakeBoldText = true
            }
        }

        // Apply span to "Read Less" part only
        val start = builder.length - suffix.length
        builder.setSpan(readLessSpan, start, builder.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        // Remove restrictions to show the full layout text
        textView.maxLines = Integer.MAX_VALUE
        textView.text = builder
    }

    private fun setupRecyclerView() = with(binding) {
        receivedQuotationRV.layoutManager = LinearLayoutManager(this@VendorDetailActivity)
        receivedQuotationRV.adapter = receivedQuotationAdapter
        receivedQuotationAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}
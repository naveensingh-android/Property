package com.app.property.ui.activities.buyerFlow

import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.AmenitiesAdapter
import com.app.property.adapter.agentFlowAdapter.NearbyLocationsAdapter
import com.app.property.adapter.agentFlowAdapter.NearbyVendorsAdapter
import com.app.property.adapter.agentFlowAdapter.RatingReviewsAdapter
import com.app.property.adapter.buyerFlowAdapter.AirnbDetailRatingAdapter
import com.app.property.databinding.ActivityAirbnbDetailBinding

class AirbnbDetailActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityAirbnbDetailBinding.inflate(layoutInflater)
    }
    private val reviewsAdapter by lazy { AirnbDetailRatingAdapter() }
    private val nearbyVendorsAdapter by lazy { NearbyVendorsAdapter() }
    private val amenitiesAdapter by lazy { AmenitiesAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
        setUpRating()
        setupNearbyLocations()
        setupAmenities()
        initRecyclerView()
        val description = "Nestled in the heart of Staten Island, this luxurious 10-bedroom villa offers the perfect blend of modern living and serene privacy. Spread across 5500 sq ft, the home features expansive living area and premium finishes throughout."

        setDescriptionWithReadMore(binding.aboutPropertyTV, description)

    }
    private fun initRecyclerView() = with(binding.ratingReviewsRV) {
        layoutManager = LinearLayoutManager(this@AirbnbDetailActivity, LinearLayoutManager.HORIZONTAL, false)
        adapter = reviewsAdapter

        reviewsAdapter.submitList(List(4) { Any() })
    }

    private fun setupAmenities() = with(binding) {
        amenitiesRV.layoutManager = GridLayoutManager(this@AirbnbDetailActivity, 2)
        amenitiesRV.adapter = amenitiesAdapter
        val dummyAmenities = listOf(
            "Pool" to R.drawable.ic_dummy_location,
            "Private garden" to R.drawable.ic_dummy_location,
            "Parking" to R.drawable.ic_dummy_location,
            "Built in wardrobes" to R.drawable.ic_dummy_location,
            "Furnished" to R.drawable.ic_dummy_location,
            "Kitchen Appliances" to R.drawable.ic_dummy_location,
            "Central AC" to R.drawable.ic_dummy_location,
            "Zen Area" to R.drawable.ic_dummy_location,
            "Balcony" to R.drawable.ic_dummy_location,
            "Gym Area" to R.drawable.ic_dummy_location
        )
        amenitiesAdapter.submitList(dummyAmenities)
    }

    private fun setDescriptionWithReadMore(
        textView: TextView,
        fullText: String,
        maxLines: Int = 4
    ) {
        textView.highlightColor = Color.TRANSPARENT
        textView.movementMethod = LinkMovementMethod.getInstance()
        textView.text = fullText

        textView.post {
            if (textView.lineCount > maxLines) {
                setCollapsedText(textView, fullText, maxLines)
            }
        }
    }
    private fun setCollapsedText(textView: TextView, fullText: String, maxLines: Int) {
        val layout = textView.layout ?: return
        val lineEndIndex = layout.getLineEnd(maxLines - 1)

        val suffix = "... Read More"
        val countToSub = if (lineEndIndex > 15) 15 else 0
        val truncatedText = fullText.substring(0, lineEndIndex - countToSub).trim()

        val spannable = SpannableString("$truncatedText$suffix")

        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                setExpandedText(textView, fullText, maxLines)
            }

            override fun updateDrawState(ds: TextPaint) {
                ds.color = ContextCompat.getColor(textView.context, R.color.light_sky_color)
                ds.typeface = ResourcesCompat.getFont(textView.context, R.font.proxima_nova_medium)
                ds.isUnderlineText = false
            }
        }

        val start = spannable.indexOf("Read More")
        if (start != -1) {
            spannable.setSpan(clickableSpan, start, spannable.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }

        textView.maxLines = maxLines
        textView.text = spannable
    }

    private fun setExpandedText(textView: TextView, fullText: String, maxLines: Int) {
        val suffix = " Read Less"
        val spannable = SpannableString("$fullText$suffix")

        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                setCollapsedText(textView, fullText, maxLines)
            }

            override fun updateDrawState(ds: TextPaint) {
                ds.color = ContextCompat.getColor(textView.context, R.color.light_sky_color)
                ds.typeface = ResourcesCompat.getFont(textView.context, R.font.proxima_nova_medium)
                ds.isUnderlineText = false
            }
        }

        val start = spannable.lastIndexOf("Read Less")
        if (start != -1) {
            spannable.setSpan(clickableSpan, start, spannable.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }

        textView.maxLines = Int.MAX_VALUE
        textView.text = spannable
    }

    private fun setUpRating() = with(binding) {
        val skyWhite = ContextCompat.getColor(this@AirbnbDetailActivity, R.color.sky_white1)
        val selectedRed = ContextCompat.getColor(this@AirbnbDetailActivity, R.color.yellow_color)

        ratingView.apply {
            setColors(emptyColor = skyWhite, filledColor = selectedRed)
            setRating(4.0f)
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
        shareIV.setOnClickListener {
            sharePropertyDetails()
        }
    }


    private fun sharePropertyDetails() {
        val propertyTitle = "Luxurious 10-bedroom villa in Staten Island"
        val shareMessage = "Check out this amazing property: $propertyTitle\n\nDownload our app to see more details!"

        val shareIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(android.content.Intent.EXTRA_SUBJECT, "Property Detail")
            putExtra(android.content.Intent.EXTRA_TEXT, shareMessage)
        }

        startActivity(android.content.Intent.createChooser(shareIntent, "Share via"))
    }

    private fun setupNearbyLocations() = with(binding) {
        val locations = listOf("Schools", "Parks", "Airports", "Bus Stands", "Hospitals")
        val adapter = NearbyLocationsAdapter { selectedItem -> }
        nearbyLocationsRV.layoutManager = LinearLayoutManager(this@AirbnbDetailActivity, LinearLayoutManager.HORIZONTAL, false)
        nearbyLocationsRV.adapter = adapter
        adapter.submitList(locations)
    }

}
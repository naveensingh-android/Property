package com.app.property.ui.activities

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.AmenitiesAdapter
import com.app.property.adapter.agentFlowAdapter.LocationsAdapter
import com.app.property.adapter.agentFlowAdapter.NearbyLocationsAdapter
import com.app.property.adapter.agentFlowAdapter.PropertyDetailAdapter
import com.app.property.databinding.ActivityComingSoonPropertyDetailBinding
import com.app.property.databinding.BottomsheetRemovePropertyBinding
import com.app.property.utils.setSafeOnClickListener
import com.google.android.material.bottomsheet.BottomSheetDialog

class ComingSoonPropertyDetailActivity : AppCompatActivity() {

    private val binding: ActivityComingSoonPropertyDetailBinding by lazy {
        ActivityComingSoonPropertyDetailBinding.inflate(layoutInflater)
    }
    private val amenitiesAdapter by lazy { AmenitiesAdapter() }
    private var isLiked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupNearbyLocations()
        setupRecycler()
        setupClicks()
        setupAmenities()
        setupNearbyLocationsList()

        val description = "Nestled in the heart of Staten Island, this luxurious 10-bedroom villa offers the perfect blend of modern living and serene privacy. Spread across 5500 sq ft, the home features expansive living area and premium finishes throughout."

        setDescriptionWithReadMore(binding.aboutPropertyTV, description)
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


    private fun setupAmenities() = with(binding) {
        amenitiesRV.layoutManager = GridLayoutManager(this@ComingSoonPropertyDetailActivity, 2)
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

    private fun setupNearbyLocationsList() = with(binding) {
        val adapter = LocationsAdapter()
        locationsRV.layoutManager = LinearLayoutManager(this@ComingSoonPropertyDetailActivity)
        locationsRV.adapter = adapter
        val locations = listOf(
            Triple("Long Island University", "Brooklyn Campus", "0.4 miles"),
            Triple("City Hospital", "Staten Island", "1.2 miles"),
            Triple("Central Park", "New York", "2.0 miles"),
            Triple("Bus Stand", "Main Road", "0.8 miles"),
            Triple("Airport", "JFK International", "12 miles")
        )
        adapter.submitList(locations)
    }

    private fun setupRecycler() = with(binding) {
        propertyDetailRV.apply {
            layoutManager = LinearLayoutManager(this@ComingSoonPropertyDetailActivity)
            adapter = PropertyDetailAdapter()
        }
    }

    private fun setupNearbyLocations() = with(binding) {
        val locations = listOf("Schools", "Parks", "Airports", "Bus Stands", "Hospitals")
        val adapter = NearbyLocationsAdapter { selectedItem -> }
        nearbyLocationsRV.layoutManager = LinearLayoutManager(this@ComingSoonPropertyDetailActivity, LinearLayoutManager.HORIZONTAL, false)
        nearbyLocationsRV.adapter = adapter
        adapter.submitList(locations)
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

    private fun setupClicks() = with(binding) {
        viewMoreTV.setSafeOnClickListener {
            val intent = Intent(this@ComingSoonPropertyDetailActivity, NearbyLocationsActivity::class.java)
            startActivity(intent)
        }

//        removePropertyTV.setSafeOnClickListener {
//            openRemovePropertyBottomSheet()
//        }

        backIV.setSafeOnClickListener { finish() }

        shareIV.setOnClickListener {
            sharePropertyDetails()
        }

        likeIV.setOnClickListener {
            isLiked = !isLiked

            if (isLiked) {
                likeIV.setImageResource(R.drawable.ic_heart_red)
                likeIV.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100).withEndAction {
                    likeIV.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100).start()
                }.start()
            } else {
                likeIV.setImageResource(R.drawable.ic_like_heart)
            }
        }
    }


//    private fun openRemovePropertyBottomSheet() {
//
//        val bottomBinding =
//            BottomsheetRemovePropertyBinding.inflate(LayoutInflater.from(this))
//
//        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
//        dialog.setContentView(bottomBinding.root)
//
//        bottomBinding.cancelCL.setOnClickListener {
//            dialog.dismiss()
//        }
//        bottomBinding.removeCL.setOnClickListener {
//            dialog.dismiss()
//        }
//        dialog.show()
//    }
}
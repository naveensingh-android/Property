package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.AcceptedRequestsAdapter
import com.app.property.adapter.agentFlowAdapter.AgentCommentAdapter
import com.app.property.adapter.agentFlowAdapter.AmenitiesAdapter
import com.app.property.adapter.agentFlowAdapter.BuildingInformationAdapter
import com.app.property.adapter.agentFlowAdapter.ImagesViewPagerAdapter
import com.app.property.adapter.agentFlowAdapter.LocationsAdapter
import com.app.property.adapter.agentFlowAdapter.NearbyLocationsAdapter
import com.app.property.adapter.agentFlowAdapter.NearbyVendorsAdapter
import com.app.property.adapter.agentFlowAdapter.PendingRequestsAdapter
import com.app.property.adapter.agentFlowAdapter.PropertyDetailsAdapter
import com.app.property.databinding.ActivityYourListedPropertiesDetailBinding
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showDatePicker
import com.app.property.utils.showTimePicker
import com.google.android.material.tabs.TabLayoutMediator

class YourListedPropertiesDetailActivity : AppCompatActivity() {

    private val binding: ActivityYourListedPropertiesDetailBinding by lazy {
        ActivityYourListedPropertiesDetailBinding.inflate(layoutInflater)
    }
    private val detailsAdapter by lazy { PropertyDetailsAdapter() }
    private val imagesAdapter by lazy { ImagesViewPagerAdapter() }
    private val amenitiesAdapter by lazy { AmenitiesAdapter() }
    private val buildingInfoAdapter by lazy { BuildingInformationAdapter() }

    private val agentCommentAdapter by lazy { AgentCommentAdapter() }
    private val nearbyVendorsAdapter by lazy { NearbyVendorsAdapter() }

    private var isLiked = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        val fullText = "Your very long property description goes here... " +
                "This text needs to be long enough to exceed four lines so that " +
                "the 'Read More' functionality actually triggers and allows the " +
                "user to navigate to the next screen for the full details."

        binding.aboutPropertyTV.text = fullText

        // Post to the message queue so it runs after layout pass
        binding.aboutPropertyTV.post {
            val lineCount = binding.aboutPropertyTV.lineCount
            if (lineCount >= 4) {
                addReadMore(fullText)
            }
        }

        setupViewPager()
        setupUI()
        setupClicks()
        setUpRecyclerViewUI()
        setupAmenities()
        setupBuildingInfo()
        setupNearbyLocations()
        setupNearbyLocationsList()
        setupCommentRecyclerViewUI()
//        setupCommentInput()
        setupPendingTourRecyclerViews()
        setupFeedBackCommentRecyclerViewUI()
        initVendorsRecyclerView()

    }


    private fun initVendorsRecyclerView() {
        binding.nearbyVendorsRV.apply {
            // 1. Set Horizontal Layout Manager
            layoutManager = LinearLayoutManager(
                this@YourListedPropertiesDetailActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = nearbyVendorsAdapter
            val snapHelper = LinearSnapHelper()
            snapHelper.attachToRecyclerView(this)
            nearbyVendorsAdapter.submitList(List(4) { Unit })
        }
    }

    private fun setupPendingTourRecyclerViews() = with(binding) {
        // Setup Pending RV
        pendingTourRV.layoutManager = LinearLayoutManager(this@YourListedPropertiesDetailActivity)
        pendingTourRV.adapter = AcceptedRequestsAdapter()


    }


    private fun setupCommentRecyclerViewUI() {
        binding.agentCommentRV.apply {
            adapter = agentCommentAdapter
            agentCommentAdapter.submitList(List(3) { Unit })
        }
    }


    private fun setupFeedBackCommentRecyclerViewUI() {
        binding.viewFeedbackPrivatelyRV.apply {
            adapter = agentCommentAdapter
            agentCommentAdapter.submitList(List(3) { Unit })
        }
    }


    private fun setupNearbyLocationsList() = with(binding) {
        val adapter = LocationsAdapter()
        locationsRV.layoutManager = LinearLayoutManager(this@YourListedPropertiesDetailActivity)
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


    private fun setupNearbyLocations() = with(binding) {
        val locations = listOf("Schools", "Parks", "Airports", "Bus Stands", "Hospitals")
        val adapter = NearbyLocationsAdapter { selectedItem -> }
        nearbyLocationsRV.layoutManager = LinearLayoutManager(this@YourListedPropertiesDetailActivity, LinearLayoutManager.HORIZONTAL, false)
        nearbyLocationsRV.adapter = adapter
        adapter.submitList(locations)
    }

    private fun addReadMore(fullText: String) {
        val textView = binding.aboutPropertyTV

        // Ensure we are working with the full text initially
        textView.text = fullText

        textView.post {
            val layout = textView.layout
            if (layout != null) {
                val lineCount = layout.lineCount

                // Only apply Read More if the text actually exceeds 4 lines
                if (lineCount > 4) {
                    val readMoreText = "... Read More"

                    // getLineEnd(3) gives the character index at the end of the 4th line
                    val lastCharIndex = layout.getLineEnd(3)

                    // We cut the text a bit earlier to ensure "Read More" fits on the same line
                    val cutIndex = (lastCharIndex - readMoreText.length - 5).coerceAtLeast(0)

                    val truncatedText = fullText.substring(0, cutIndex)
                    val spannable = SpannableString(truncatedText + readMoreText)

                    val clickableSpan = object : ClickableSpan() {
                        override fun onClick(view: View) {
                            val intent = Intent(this@YourListedPropertiesDetailActivity, AboutPropertyActivity::class.java)
                            intent.putExtra("FULL_TEXT", fullText)
                            startActivity(intent)
                        }

                        override fun updateDrawState(ds: TextPaint) {
                            super.updateDrawState(ds)
                            ds.isUnderlineText = false
                            ds.color = ContextCompat.getColor(this@YourListedPropertiesDetailActivity, R.color.light_sky_color)
                            ds.isFakeBoldText = true
                        }
                    }

                    val start = spannable.indexOf(readMoreText)
                    val end = spannable.length
                    if (start != -1) {
                        spannable.setSpan(clickableSpan, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                    }

                    // IMPORTANT: Disable maxLines so our custom truncation is visible
                    textView.maxLines = Integer.MAX_VALUE
                    textView.text = spannable
                    textView.movementMethod = LinkMovementMethod.getInstance()
                }
            }
        }
    }

    private fun setupBuildingInfo() = with(binding) {
        // Change GridLayoutManager to LinearLayoutManager for a vertical list
        buildingInformationRV.layoutManager =
            LinearLayoutManager(this@YourListedPropertiesDetailActivity)
        buildingInformationRV.adapter = buildingInfoAdapter

        val buildingData = listOf(
            Pair("Stories", "10"),
            Pair("Year Built", "2024")
        )
        buildingInfoAdapter.submitList(buildingData)
    }

    private fun setupAmenities() = with(binding) {
        amenitiesRV.layoutManager = GridLayoutManager(this@YourListedPropertiesDetailActivity, 2)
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

    private fun setUpRecyclerViewUI() = with(binding) {
        propertyDetailsRV.adapter = detailsAdapter

        val propertyInfo = listOf(
            Pair("Status:", "Active"),
            Pair("Taxes", "$6,566 / Year"),
            Pair("HOA Fees", "$120 / Month"),
            Pair("Year Built", "2020"),
            Pair("County", "San Fernando Valley"),
            Pair("Property Type:", "Condo"),
            Pair("DOM:", "45 Days"),
            Pair("Property Size:", "3200 sq. ft"),
            Pair("Bedrooms:", "4 + Maid"),
            Pair("Bathrooms:", "4")
        )

        detailsAdapter.submitList(propertyInfo)
    }

    private fun setupViewPager() = with(binding) {
        viewPager.adapter = imagesAdapter

        val images = listOf(
            R.drawable.ic_property_im,
            R.drawable.ic_property_im,
            R.drawable.ic_property_im,
            R.drawable.ic_property_im
        )
        imagesAdapter.submitList(images)

        TabLayoutMediator(tabLayoutIndicator, viewPager) { tab, _ ->
            tab.view.setPadding(0, 0, 0, 0)
        }.attach()

        val tabs = tabLayoutIndicator.getChildAt(0) as ViewGroup
        val activeWidth = resources.getDimensionPixelSize(com.intuit.sdp.R.dimen._34sdp)
        val inactiveWidth = resources.getDimensionPixelSize(com.intuit.sdp.R.dimen._17sdp)

        for (i in 0 until tabs.childCount) {
            val tabView = tabs.getChildAt(i)
            val p = tabView.layoutParams as ViewGroup.MarginLayoutParams
            p.setMargins(4, 0, 4, 0)

            if (i == 0) {
                p.width = activeWidth
            } else {
                p.width = inactiveWidth
            }
            tabView.layoutParams = p
        }

        tabLayoutIndicator.addOnTabSelectedListener(object : com.google.android.material.tabs.TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                val layoutParams = tab?.view?.layoutParams as? ViewGroup.MarginLayoutParams
                layoutParams?.width = activeWidth
                tab?.view?.layoutParams = layoutParams
            }

            override fun onTabUnselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                val layoutParams = tab?.view?.layoutParams as? ViewGroup.MarginLayoutParams
                layoutParams?.width = inactiveWidth
                tab?.view?.layoutParams = layoutParams
            }

            override fun onTabReselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {}
        })
    }

    private fun setupUI() {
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
        agentCommentViewAllTV.setSafeOnClickListener {
            val intent = Intent(this@YourListedPropertiesDetailActivity , AgentCommentsActivity::class.java)
            startActivity(intent)
        }



        imageCountTV.setSafeOnClickListener {
            val intent = Intent(this@YourListedPropertiesDetailActivity, PropertyImagesActivity::class.java)
            startActivity(intent)
        }

        backIV.setOnClickListener { finish() }

        viewMoreTV.setSafeOnClickListener {
            val intent = Intent(this@YourListedPropertiesDetailActivity, NearbyLocationsActivity::class.java)
            startActivity(intent)
        }

        mortageCalculateTV.setSafeOnClickListener {
            val intent = Intent(this@YourListedPropertiesDetailActivity, MortageCalculateActivity::class.java)
            startActivity(intent)
        }

        completeTitleTV.setSafeOnClickListener {
            val intent = Intent(this@YourListedPropertiesDetailActivity,ShortTermCalculatorCalendarActivity::class.java)
            startActivity(intent)
        }

        shareIV.setOnClickListener {
            sharePropertyDetails()
        }

        likeIV.setOnClickListener {
            // 1. Toggle the boolean state
            isLiked = !isLiked

            if (isLiked) {
                binding.likeIV.setImageResource(R.drawable.ic_heart_red)
            } else {
                binding.likeIV.setImageResource(R.drawable.ic_heart_white)
            }

        }


    }




}
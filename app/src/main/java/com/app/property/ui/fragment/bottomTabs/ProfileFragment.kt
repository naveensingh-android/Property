package com.app.property.ui.fragment.bottomTabs

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.PagerSnapHelper
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.LatestCommentsAdapter
import com.app.property.adapter.agentFlowAdapter.SavedPropertiesAdapter
import com.app.property.adapter.agentFlowAdapter.TourRequestsAdapter
import com.app.property.adapter.agentFlowAdapter.YourPropertiesAdapter
import com.app.property.databinding.FragmentProfileBinding
import com.app.property.ui.activities.AllPropertyTourRequestActivity
import com.app.property.ui.activities.EditProfileActivity
import com.app.property.ui.activities.RatingReviewsActivity
import com.app.property.ui.activities.SavedPropertiesActivity
import com.app.property.ui.activities.SettingsActivity
import com.app.property.ui.activities.YourListedPropertiesViewActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.vendorFlow.FavoriteActivity
import com.app.property.utils.setSafeOnClickListener

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private var isHeartSelected = false

    private val mYourAdapter by lazy { YourPropertiesAdapter() }
    private val mSavedAdapter by lazy { SavedPropertiesAdapter() }
    private val mTourAdapter by lazy { TourRequestsAdapter() }
    private val mCommentsAdapter by lazy { LatestCommentsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentProfileBinding.bind(view)
        setupUI()
        setupClicks()
        setUpRating()
    }

    private fun setUpRating() = with(binding) {
        val skyWhite = ContextCompat.getColor(requireContext(), R.color.sky_white1)
        val selectedRed = ContextCompat.getColor(requireContext(), R.color.yellow_color)

        ratingView.apply {
            setColors(emptyColor = skyWhite, filledColor = selectedRed)
            setRating(4.0f)
        }
    }

    private fun setupClicks() = with(binding) {

//        ratingBar.setOnTouchListener { view, event ->
//            // 1. Let the RatingBar process the touch event first so the stars fill up visually
//            view.onTouchEvent(event)
//
//            // 2. Detect when the user stops sliding/tapping and lifts their finger
//            if (event.action == MotionEvent.ACTION_UP) {
//                // Check if the release happened within the horizontal bounds of the rating bar
//                if (event.x >= 0 && event.x <= view.width && event.y >= 0 && event.y <= view.height) {
//
//                    // Open your Activity seamlessly
//                    val intent = Intent(requireContext(), RatingReviewsActivity::class.java)
//                    startActivity(intent)
//                }
//            }
//
//            true // Consume the event to ensure smooth touch tracking
//        }

        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }


        tourRequestsViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), AllPropertyTourRequestActivity::class.java)
            startActivity(intent)
        }

        savedPropertiesViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), SavedPropertiesActivity::class.java)
            startActivity(intent)
        }

        yourListedPropertiesViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), YourListedPropertiesViewActivity::class.java)
            startActivity(intent)
        }

        progressCV.setSafeOnClickListener {
            val intent = Intent(requireContext(), EditProfileActivity::class.java)
            startActivity(intent)
        }

        heartIV.setSafeOnClickListener {
            val intent = Intent(requireContext(), FavoriteActivity::class.java)
            startActivity(intent)
        }

        reviewsCountTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), RatingReviewsActivity::class.java)
            startActivity(intent)
        }

        editProfileTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), EditProfileActivity::class.java)
            startActivity(intent)
        }

        settingIV.setSafeOnClickListener {
            val intent = Intent(requireContext(), SettingsActivity::class.java)
            startActivity(intent)
        }

//        heartIV.setSafeOnClickListener {
//            isHeartSelected = !isHeartSelected
//
//            if (isHeartSelected) {
//                heartIV.setImageResource(R.drawable.ic_heart_white)
//            } else {
//                heartIV.setImageResource(R.drawable.ic_heart_red)
//            }
//        }
    }

    private fun setupUI() = with(binding) {
        val dummyList = listOf(1, 2, 3, 4)

        yourPropertiesRV.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            val snapHelper = PagerSnapHelper()
            if (onFlingListener == null) snapHelper.attachToRecyclerView(this)
            adapter = mYourAdapter
        }

        savedPropertiesRV.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            val snapHelper = LinearSnapHelper()
            if (onFlingListener == null) snapHelper.attachToRecyclerView(this)
            adapter = mSavedAdapter
        }

        tourRequestsRV.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            val snapHelper = LinearSnapHelper()
            if (onFlingListener == null) snapHelper.attachToRecyclerView(this)
            adapter = mTourAdapter
        }

//        latestCommentsRV.apply {
//            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
//            adapter = mCommentsAdapter
//        }

        mYourAdapter.submitList(dummyList)
        mSavedAdapter.submitList(dummyList)
        mTourAdapter.submitList(dummyList)
        mCommentsAdapter.submitList(dummyList)
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
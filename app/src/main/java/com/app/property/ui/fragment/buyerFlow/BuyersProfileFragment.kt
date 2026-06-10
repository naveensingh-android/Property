package com.app.property.ui.fragment.buyerFlow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.YourPropertiesAdapter
import com.app.property.adapter.buyerFlowAdapter.MenuAdapter
import com.app.property.adapter.buyerFlowAdapter.TourRequestAdapter
import com.app.property.dataModel.MenuModel
import com.app.property.dataModel.TourRequest
import com.app.property.databinding.FragmentBuyersProfileBinding
import com.app.property.ui.activities.AllPropertyTourRequestActivity
import com.app.property.ui.activities.buyerFlow.AirbnbActivity
import com.app.property.ui.activities.buyerFlow.profile.BuyersEditProfileActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.buyerFlow.HidePropertiesActivity
import com.app.property.ui.activities.buyerFlow.MyPropertiesActivity
import com.app.property.ui.activities.buyerFlow.PostPurchaseHomeownerActivity
import com.app.property.ui.activities.buyerFlow.propertiesComparison.PropertiesComparisonActivity
import com.app.property.ui.activities.buyerFlow.setting.BuyerSettingActivity
import com.app.property.utils.setSafeOnClickListener


class BuyersProfileFragment : Fragment() {

    private var _binding: FragmentBuyersProfileBinding? = null
    private val binding get() = _binding!!

    private lateinit var tourAdapter: TourRequestAdapter
    private val mYourAdapter by lazy { YourPropertiesAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentBuyersProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpClicks()
        setupMenuRecyclerView()
        setupRecyclerView()
        setupUI()
    }

    private fun setUpClicks() = with(binding) {

        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }


        ivSettings.setSafeOnClickListener {
            val intent = Intent(requireContext(), BuyerSettingActivity::class.java)
            startActivity(intent)
        }

        tvEditProfile.setSafeOnClickListener {
            val intent = Intent(requireContext(), BuyersEditProfileActivity::class.java)
            startActivity(intent)
        }

        tvViewAllProperties.setSafeOnClickListener {
            val intent = Intent(requireContext(), MyPropertiesActivity::class.java)
            startActivity(intent)
        }

        tvViewAllTours.setSafeOnClickListener {
            val intent = Intent(requireContext(), AllPropertyTourRequestActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupUI() = with(binding) {
        val dummyList = listOf(1, 2, 3, 4)

        yourPropertiesRV.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            val snapHelper = PagerSnapHelper()
            if (onFlingListener == null) snapHelper.attachToRecyclerView(this)
            adapter = mYourAdapter
        }

        mYourAdapter.submitList(dummyList)

    }

    private fun setupRecyclerView() {
        val dummyData = listOf(
            TourRequest(
                id = 1,
                propertyImageRes = R.drawable.ic_image_icon,
                propertyName = "221 Douglas",
                propertyLocation = "Staten Island, New York",
                personImageRes = R.drawable.ic_image_icon,
                personName = "Michael Brown",
                personEmail = "michael.brown@gmail.com",
                personPhone = "+1 987 654 3210",
                tourDate = "18 May 2025"
            ),
            TourRequest(
                id = 2,
                propertyImageRes = R.drawable.ic_image_icon,
                propertyName = "455 Lexington Ave",
                propertyLocation = "Manhattan, New York",
                personImageRes = R.drawable.ic_image_icon,
                personName = "John Doe",
                personEmail = "john.doe@gmail.com",
                personPhone = "+1 234 567 8901",
                tourDate = "20 May 2025"
            )
        )

        tourAdapter = TourRequestAdapter(dummyData) { selectedItem ->

        }

        binding.rvTourRequests.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false) // Horizontal list based on screenshot crop
            adapter = tourAdapter
            setHasFixedSize(true)
        }
    }
    private fun setupMenuRecyclerView() {
        val menuItems = arrayListOf(
            MenuModel(0, "Hide Properties", R.drawable.ic_hide_property_icon),
            MenuModel(1, "Compared Properties", R.drawable.ic_compared_property_icon, "3"),
            MenuModel(2, "Airbnb", R.drawable.ic_airbnb_icon),
            MenuModel(3, "Post-purchase Homeowner", R.drawable.ic_homeowner_icon)
        )

        binding.rvMenuItems.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = MenuAdapter(menuItems) { item ->

                when (item.id) {
                    0 -> {
                        startActivity(
                            Intent(requireContext(), HidePropertiesActivity::class.java)
                        )
                    }

                    1 -> {
                        startActivity(
                            Intent(requireContext(), PropertiesComparisonActivity::class.java)
                        )
                    }

                    2 -> {
                        startActivity(
                            Intent(requireContext(), AirbnbActivity::class.java)
                        )
                    }

                    3 -> {
                        startActivity(
                            Intent(requireContext(), PostPurchaseHomeownerActivity::class.java)
                        )
                    }
                }
            }
            isNestedScrollingEnabled = false
        }
    }
}
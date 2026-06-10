package com.app.property.ui.fragment.buyerFlow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.SavedPropertiesAdapter
import com.app.property.adapter.buyerFlowAdapter.AgentAdapter
import com.app.property.adapter.buyerFlowAdapter.LuxuryAdapter
import com.app.property.adapter.buyerFlowAdapter.RecentSearchAdapter
import com.app.property.adapter.buyerFlowAdapter.RecentlyAddedPropertiesAdapter
import com.app.property.adapter.buyerFlowAdapter.ServiceAdapter
import com.app.property.dataModel.AgentModel
import com.app.property.dataModel.LuxuryProperty
import com.app.property.dataModel.RecentSearch
import com.app.property.dataModel.ServiceModel
import com.app.property.databinding.FragmentBuyersHomeBinding
import com.app.property.ui.activities.NotificationsActivity
import com.app.property.ui.activities.buyerFlow.BuyPropertiesDetailActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.buyerFlow.PostPropertyActivity
import com.app.property.ui.activities.buyerFlow.buyPropertiesDetail.BuyersPropertyDetailActivity
import com.app.property.ui.activities.buyerFlow.postProperty.BuyersPostPropertyActivity
import com.app.property.ui.activities.buyerFlow.topAgents.BuyersAgentListingActivity
import com.app.property.ui.activities.buyerFlow.topAgents.BuyersPropertyServicesActivity
import com.app.property.utils.setSafeOnClickListener

class BuyersHomeFragment : Fragment() {

    private var isBuySelected = true

    private var _binding: FragmentBuyersHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var propertyList: List<LuxuryProperty>
    private val mSavedAdapter by lazy {
        RecentlyAddedPropertiesAdapter {

            startActivity(
                Intent(
                    requireContext(),
                    BuyersPropertyDetailActivity::class.java
                )
            )

        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBuyersHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpClicks()
        setupUI()
        setupTabs()
        setServiceRecyclerView()
        setAgentsRecyclerView()
        setUpLuxuryRecyclerView()
        setupRecentSearchesRecyclerView()
    }


    private fun setupTabs() = with(binding) {

        buyTV.setOnClickListener {
            isBuySelected = true
            updateTabs()
        }

        rentTV.setOnClickListener {
            isBuySelected = false
            updateTabs()
        }

        updateTabs()
    }

    private fun updateTabs() = with(binding) {

        if (isBuySelected) {

            buyTV.setBackgroundResource(R.drawable.bg_sky_blue_background)
            buyTV.setTextColor(resources.getColor(R.color.white, null))
            buyTV.setCompoundDrawablesWithIntrinsicBounds(
                R.drawable.ic_home_dollar_icon, 0, 0, 0
            )

            rentTV.setBackgroundResource(android.R.color.transparent)
            rentTV.setTextColor(resources.getColor(R.color.black, null))
            rentTV.setCompoundDrawablesWithIntrinsicBounds(
                R.drawable.ic_black_home_dollar_icon, 0, 0, 0
            )

        } else {

            rentTV.setBackgroundResource(R.drawable.bg_sky_blue_background)
            rentTV.setTextColor(resources.getColor(R.color.white, null))
            rentTV.setCompoundDrawablesWithIntrinsicBounds(
                R.drawable.ic_home_dollar_icon, 0, 0, 0
            )

            buyTV.setBackgroundResource(android.R.color.transparent)
            buyTV.setTextColor(resources.getColor(R.color.black, null))
            buyTV.setCompoundDrawablesWithIntrinsicBounds(
                R.drawable.ic_black_home_dollar_icon, 0, 0, 0
            )
        }
    }

    private fun setUpClicks() = with(binding) {

        postTV.setOnClickListener {
            val intent = Intent(requireContext(), BuyersPostPropertyActivity::class.java)
            startActivity(intent)
        }
        searchBlueIV.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }

        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }

        topAgentsViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), BuyersAgentListingActivity::class.java)
            startActivity(intent)
        }

        propertyServicesViewAllTV.setSafeOnClickListener {
            val intent = Intent(requireContext(), BuyersPropertyServicesActivity::class.java)
            startActivity(intent)
        }

        notificationIV.setSafeOnClickListener {
            val intent = Intent(requireContext(), NotificationsActivity::class.java)
            startActivity(intent)
        }

    }

    private fun setupUI() {
        val dummyList = listOf(1, 2, 3, 4)

        binding.savedPropertiesRV.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )

            val snapHelper = LinearSnapHelper()
            if (onFlingListener == null) snapHelper.attachToRecyclerView(this)

            adapter = mSavedAdapter
        }

        mSavedAdapter.submitList(dummyList)
    }

    private fun setServiceRecyclerView() {
        val services = listOf(
            ServiceModel(1, getString(R.string.home_cleaning), R.drawable.ic_service_imagesss),
            ServiceModel(2, getString(R.string.plumbing_repairs), R.drawable.ic_service_imagesss),
            ServiceModel(3, getString(R.string.pest_control), R.drawable.ic_service_imagesss),
            ServiceModel(4, getString(R.string.electrician), R.drawable.ic_service_imagesss),
            ServiceModel(5, getString(R.string.moving_services), R.drawable.ic_service_imagesss)
        )

        binding.servicesRV.apply {
            layoutManager = GridLayoutManager(
                requireContext(),
                2,
                GridLayoutManager.HORIZONTAL,
                false
            )
            adapter = ServiceAdapter(services)
            setHasFixedSize(true)
        }
    }

    private fun setAgentsRecyclerView() {
        val agents = listOf(
            AgentModel(1, getString(R.string.ava_reynolds), getString(R.string._5_0), R.drawable.ic_profile_image),
            AgentModel(2, getString(R.string.ethan_brooks), getString(R.string._4_5), R.drawable.ic_profile_image),
            AgentModel(3, getString(R.string.isabella_wilson), getString(R.string._4_8), R.drawable.ic_profile_image)
        )

        binding.agentsRV.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = AgentAdapter(agents){

            }
        }
    }

    private fun setUpLuxuryRecyclerView() {

        propertyList = listOf(
            LuxuryProperty(1, R.drawable.ic_luxury_penthouse,
                getString(R.string.luxuury_penthouse),
                getString(R.string.manhattaan_new_york),
                getString(R.string._5_899)
            ),
            LuxuryProperty(2, R.drawable.ic_luxury_penthouse,
                getString(R.string.ocean_view_villa),
                getString(R.string.miami_florida),
                "$7,200"
            ),
            LuxuryProperty(3, R.drawable.ic_luxury_penthouse,
                getString(R.string.modern_loft),
                getString(R.string.london_uk),
                getString(R.string._4_500)
            )
        )

        val layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL,
            false
        )

        binding.luxuryRV.apply {
            this.layoutManager = layoutManager
            adapter = LuxuryAdapter(propertyList) { property ->

                startActivity(
                    Intent(
                        requireContext(),
                        BuyersPropertyDetailActivity::class.java
                    )
                )

            }

            PagerSnapHelper().attachToRecyclerView(this)

            addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                    if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                        val snapView = PagerSnapHelper().findSnapView(layoutManager)
                        val pos = snapView?.let { layoutManager.getPosition(it) }

                        if (pos != null && pos != RecyclerView.NO_POSITION) {
                            setupIndicators(pos)
                        }
                    }
                }
            })
        }

        setupIndicators(0)
    }

    private fun setupIndicators(activePosition: Int) {
        binding.indicatorContainer.removeAllViews()

        propertyList.forEachIndexed { index, _ ->
            val dot = ImageView(requireContext())

            val size = 10.dpToPx()
            val params = LinearLayout.LayoutParams(size, size)
            params.setMargins(8, 0, 8, 0)

            dot.layoutParams = params
            dot.scaleType = ImageView.ScaleType.FIT_CENTER

            dot.setImageResource(
                if (index == activePosition)
                    R.drawable.dot_active
                else
                    R.drawable.dot_inactive
            )

            binding.indicatorContainer.addView(dot)
        }
    }

    private fun Int.dpToPx(): Int =
        (this * resources.displayMetrics.density).toInt()

    private fun setupRecentSearchesRecyclerView() {

        val data = listOf(
            RecentSearch(getString(R.string.rent_manhattan_hollywood_heights_ii_2bhk_apartment_150_250_furns)),
            RecentSearch(getString(R.string.buy_manhattan_market_4bhk_studio_2000_unfurnished))
        )

        binding.recentSearchesRV.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )

            adapter = RecentSearchAdapter(data) {

//                startActivity(Intent(requireContext(), BuyPropertiesDetailActivity::class.java
//                    )
//                )

            }

            setHasFixedSize(true)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
package com.app.property.ui.fragment.buyerFlow

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.FilterAdapter
import com.app.property.adapter.buyerFlowAdapter.PropertyDetailAdapter
import com.app.property.adapter.buyerFlowAdapter.RecentlyViewedAdapter
import com.app.property.adapter.buyerFlowAdapter.SearchHistoryAdapter
import com.app.property.dataModel.PropertyImage
import com.app.property.dataModel.PropertyListing
import com.app.property.dataModel.RecentlyViewedModel
import com.app.property.dataModel.SearchHistory
import com.app.property.databinding.FragmentBuyersSearchBinding
import com.app.property.ui.activities.buyerFlow.BuyersFilterFullViewActivity
import com.app.property.ui.activities.buyerFlow.MarketTrendActivity
import com.app.property.ui.activities.buyerFlow.RequestAccessActivity
import com.app.property.ui.activities.buyerFlow.setting.BuyerSettingActivity

class BuyersSearchFragment : Fragment() {

    private var _binding: FragmentBuyersSearchBinding? = null
    private val binding get() = _binding!!

    private val sharedPool = RecyclerView.RecycledViewPool()
    private lateinit var historyAdapter: SearchHistoryAdapter
    private lateinit var adapter: RecentlyViewedAdapter
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBuyersSearchBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSuggestionRecyclerView()
        setupMainRecyclerView()
        setupSearchTextWatcher()
        setupFilterRecyclerView()
        setClicks()
    }
    private fun setClicks(){
        binding.apply {
            filterIV.setOnClickListener {
                val intent = Intent(requireContext(), BuyersFilterFullViewActivity::class.java)
                startActivity(intent)
            }
            exploreUserCL.setOnClickListener {
                val intent = Intent(requireContext(), MarketTrendActivity::class.java)
                startActivity(intent)
            }
            searchesTV.setOnClickListener {
                val intent = Intent(requireContext(), RequestAccessActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun setupFilterRecyclerView() {
        val filters = listOf("Buy", "$500 - $2500", "Under Construction")

        binding.filterRV.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = FilterAdapter(filters)
        }
    }
    private fun setupSearchTextWatcher() {
        binding.searchLocationET.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()

                if (query.isNotEmpty()) {
                    binding.recentSearchesTV.visibility = View.GONE
                    binding.searchesTV.visibility = View.GONE
                    binding.exploreUserCL.visibility = View.GONE
                    binding.recentSearchesViewAllTV.visibility = View.GONE
                    binding.suggestionRV.visibility = View.GONE
                    binding.filterTV.visibility = View.VISIBLE
                    binding.filterRV.visibility = View.VISIBLE
                    binding.searchRV.visibility = View.VISIBLE
                    binding.filterIV.visibility = View.VISIBLE


                } else {
                    binding.recentSearchesTV.visibility = View.VISIBLE
                    binding.searchesTV.visibility = View.VISIBLE
                    binding.exploreUserCL.visibility = View.VISIBLE
                    binding.recentSearchesViewAllTV.visibility = View.VISIBLE
                    binding.suggestionRV.visibility = View.VISIBLE
                    binding.searchRV.visibility = View.GONE
                    binding.filterTV.visibility = View.GONE
                    binding.filterRV.visibility = View.GONE

                    binding.filterIV.visibility = View.GONE

                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
    private fun setupMainRecyclerView() {
        val propertyData = getDummyPropertyData()

        binding.searchRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = PropertyDetailAdapter(propertyData, sharedPool)
            setHasFixedSize(true)
        }
    }
    private fun getDummyPropertyData(): List<PropertyListing> {
        val images = listOf(
            PropertyImage(1, R.drawable.ic_luxury_penthouse),
            PropertyImage(2, R.drawable.ic_luxury_penthouse)
        )
        return listOf(
            PropertyListing(
                1,
                getString(R.string.sqft_1800),
                getString(R.string.duplex_single_family),
                getString(R.string.staten_island_new_york),
                getString(R.string.price_3995),
                images
            ),
            PropertyListing(
                2,
                getString(R.string.sqft_2200),
                getString(R.string.penthouse_double_family),
                getString(R.string.manhattan_new_york),
                getString(R.string.price_5250),
                images
            )
        )
    }
    private fun setupSuggestionRecyclerView() {
        val dataList = listOf(
            SearchHistory(1, "Manhattan Hollywood Heights"),
            SearchHistory(2, "Studio Apartment"),
            SearchHistory(3, "4BHK")
        )
        historyAdapter = SearchHistoryAdapter(dataList) { selectedItem ->
        }

        binding.suggestionRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = historyAdapter
            setHasFixedSize(true)
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
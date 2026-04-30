package com.app.property.ui.fragment.buyerFlow

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.PropertyDetailAdapter
import com.app.property.adapter.buyerFlowAdapter.SuggestionAdapter
import com.app.property.dataModel.PropertyImage
import com.app.property.dataModel.PropertyListing
import com.app.property.dataModel.SuggestionModel
import com.app.property.databinding.FragmentBuyersSearchBinding

class BuyersSearchFragment : Fragment() {

    private var _binding: FragmentBuyersSearchBinding? = null
    private val binding get() = _binding!!

    private val sharedPool = RecyclerView.RecycledViewPool()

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

        val suggestions = listOf(
            SuggestionModel(1, getString(R.string.penthouse)),
            SuggestionModel(2, getString(R.string.duplexes)),
            SuggestionModel(3, getString(R.string.under_40k)),
            SuggestionModel(4, getString(R.string.new_york))
        )

        binding.suggestionRV.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = SuggestionAdapter(suggestions)
            setHasFixedSize(true)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
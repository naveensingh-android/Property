package com.app.property.ui.fragment.buyerFlow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.AllFavouriteAdapter
import com.app.property.adapter.buyerFlowAdapter.YourSearchesAdapter
import com.app.property.dataModel.AllFavouriteModel
import com.app.property.dataModel.YourSearchesModel
import com.app.property.databinding.FragmentBuyersFavouritesBinding
import com.app.property.ui.activities.AgentListingActivity
import com.app.property.ui.activities.ComingSoonPropertiesActivity
import com.app.property.ui.activities.FilterActivity
import com.app.property.ui.activities.NearbyPropertiesMapViewActivity
import com.app.property.ui.activities.NotificationsActivity
import com.app.property.ui.activities.SelectYourLocationActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.buyerFlow.wishlist.FavoriteRentalsActivity
import com.app.property.ui.activities.vendorFlow.SearchScreenActivity
import com.app.property.utils.setSafeOnClickListener
import com.daimajia.swipe.util.Attributes

class BuyersFavouritesFragment : Fragment() {

    private var _binding: FragmentBuyersFavouritesBinding? = null
    private val binding get() = _binding!!

    private lateinit var searchAdapter: YourSearchesAdapter
    private lateinit var favouriteAdapter: AllFavouriteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBuyersFavouritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpClicks()
        setSliderRecyclerView()
        setFavouriteRecyclerview()
    }

    private fun setUpClicks() = with(binding) {

        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)


        }

    }

    private fun setSliderRecyclerView() {

        val searchList = mutableListOf<YourSearchesModel>()

        searchList.add(
            YourSearchesModel(
                "1",
                "Favorite Rentals",
                5,
                R.drawable.ic_luxury_penthouse
            )
        )

        searchList.add(
            YourSearchesModel(
                "2",
                "Dream Homes",
                3,
                R.drawable.ic_luxury_penthouse
            )
        )

        searchList.add(
            YourSearchesModel(
                "3",
                "Modern Villas",
                10,
                R.drawable.ic_luxury_penthouse
            )
        )

        searchAdapter = YourSearchesAdapter(searchList) { item ->

            val intent = Intent(
                requireContext(),
                SearchScreenActivity::class.java
            )

            startActivity(intent)
        }

        searchAdapter.mode = Attributes.Mode.Single

        binding.searchesRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = searchAdapter
        }
    }

    private fun setFavouriteRecyclerview() {
        val data = listOf(
            AllFavouriteModel(
                1, "All Favourites", listOf(
                    R.drawable.ic_luxury_penthouse,
                    R.drawable.ic_luxury_penthouse,
                    R.drawable.ic_luxury_penthouse
                )
            )
        )

        favouriteAdapter = AllFavouriteAdapter(data) { selectedItem ->
            // Handle click
                val intent = Intent(requireContext(), FavoriteRentalsActivity::class.java)
                startActivity(intent)

        }

        binding.favouriteRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = favouriteAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
package com.app.property.ui.fragment.buyersOnBoarding

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableStringBuilder
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.ClientThriveAdapter
import com.app.property.dataModel.ClientThriveModel
import com.app.property.databinding.FragmentBuyersOnBoardingStep4Binding
import com.app.property.databinding.FragmentBuyersOnBoardingStep9Binding
import com.app.property.ui.activities.basicAuth.AgentFlowBottomNavActivity
import com.app.property.ui.activities.buyerFlow.bottomnav.BuyerFlowBottomNavActivity
import com.app.property.utils.BaseOnboardingFragment
import com.app.property.utils.CustomTypefaceSpan
import com.app.property.utils.getAppFont
import com.app.property.utils.withSpan


class BuyersOnBoardingStep9Fragment : BaseOnboardingFragment() {

    private var _binding: FragmentBuyersOnBoardingStep9Binding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ClientThriveAdapter
    private var currentList = mutableListOf<ClientThriveModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentBuyersOnBoardingStep9Binding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        renderText()
        setupRecyclerView()
        loadData()
        setupClicks()
    }
    private fun renderText() {
        val boldFont: Typeface? = requireContext().getAppFont(R.font.pop_bold)
        val builder = SpannableStringBuilder()
        boldFont?.let { font ->
            builder.withSpan(CustomTypefaceSpan(font)) {
                append(getString(R.string.real_estate_is_personal_your_experience_should_be_too))
            }
        }
        builder.append(getString(R.string.your_answers_help_us_tailor_the_app_to_your_style_and_goals))
        binding.realEstateTV.text = builder
    }
    private fun setupRecyclerView() = with(binding) {
        adapter = ClientThriveAdapter { clickedItem ->
            updateSelection(clickedItem)
        }
        clientThriveRV.layoutManager = LinearLayoutManager(requireContext())
        clientThriveRV.adapter = adapter
    }

    private fun loadData() {
        currentList = mutableListOf(
            ClientThriveModel(1, getString(R.string.schools)),
            ClientThriveModel(2, getString(R.string.dog_parks)),
            ClientThriveModel(3, getString(R.string.gyms)),
            ClientThriveModel(4, getString(R.string.grocery_stores)),
            ClientThriveModel(5, getString(R.string.my_job)),

            )
        adapter.submitList(currentList)
    }

    private fun updateSelection(selectedItem: ClientThriveModel) {
        // Map creates new object copies, which DiffUtil needs to detect changes
        val updatedList = adapter.currentList.map {
            if (it.id == selectedItem.id) {
                it.copy(isSelected = !it.isSelected)
            } else {
                it
            }
        }

        // Submit the new list to the adapter
        adapter.submitList(updatedList)
    }

    private fun setupClicks() = with(binding) {

        nextTV.setOnClickListener { next() }
        skipTV.setOnClickListener {
            val intent = Intent(requireContext(), BuyerFlowBottomNavActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
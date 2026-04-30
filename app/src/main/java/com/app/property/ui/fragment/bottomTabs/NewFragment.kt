package com.app.property.ui.fragment.bottomTabs

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.NewPropertyAdapter
import com.app.property.databinding.FragmentNewBinding
import com.app.property.ui.activities.ComingSoonPropertyDetailActivity
import com.app.property.ui.activities.OthersAgentViewDetailActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.utils.setSafeOnClickListener

class NewFragment : Fragment() {

    private var _binding: FragmentNewBinding? = null
    private val binding get() = _binding!!

    private val newAdapter by lazy {
        NewPropertyAdapter { item ->
            val intent = Intent(requireContext(), OthersAgentViewDetailActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        setUpClicks()
    }

    private fun setUpClicks() =with(binding){
        askViaCL.setSafeOnClickListener {
            val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupUI() = with(binding) {
        newRV.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = newAdapter
        }

        newAdapter.submitList(listOf(1, 2, 3, 4))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
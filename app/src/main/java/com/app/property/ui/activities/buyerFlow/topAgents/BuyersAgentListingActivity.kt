package com.app.property.ui.activities.buyerFlow.topAgents

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.AgentAdapter
import com.app.property.dataModel.AgentModel
import com.app.property.databinding.ActivityBuyersAgentListingBinding
import com.app.property.ui.activities.buyerFlow.AirbnbDetailActivity

class BuyersAgentListingActivity : AppCompatActivity() {

    private val binding: ActivityBuyersAgentListingBinding by lazy {
        ActivityBuyersAgentListingBinding.inflate(layoutInflater)
    }
    private lateinit var agentAdapter: AgentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setClicks()
        initAdapter()
    }
    private fun setClicks(){
        binding.apply {
            backIV.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }

        }
    }
    private fun initAdapter() {
        val agents = listOf(
            AgentModel(1, getString(R.string.ava_reynolds), "5.0", R.drawable.ic_profile_image),
            AgentModel(2, getString(R.string.ethan_brooks), "4.5", R.drawable.ic_profile_image),
            AgentModel(3, getString(R.string.isabella_wilson), "4.8", R.drawable.ic_profile_image),
            AgentModel(4, getString(R.string.noah_williams), "4.5", R.drawable.ic_profile_image),
            AgentModel(5, getString(R.string.olivia_ross), "4.0", R.drawable.ic_profile_image),
            AgentModel(6, getString(R.string.jacob_martinez), "4.5", R.drawable.ic_profile_image)
        )
        agentAdapter = AgentAdapter(agents){selectedAgent ->
            val intent = Intent(this@BuyersAgentListingActivity , BuyersAgentProfileActivity::class.java)
            startActivity(intent)
        }

        binding.nearbyBuyersRV.apply {
            layoutManager = GridLayoutManager(this@BuyersAgentListingActivity, 2)
            adapter = agentAdapter
        }
    }
}
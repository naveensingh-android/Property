package com.app.property.ui.activities.basicAuth

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.app.property.R
import com.app.property.databinding.ActivityAgentFlowBottomNavBinding
import com.app.property.ui.fragment.bottomTabs.ChatDetailFragment
import com.app.property.ui.fragment.bottomTabs.HomeFragment
import com.app.property.ui.fragment.bottomTabs.NewFragment
import com.app.property.ui.fragment.bottomTabs.ProfileFragment
import com.app.property.ui.fragment.bottomTabs.VendorFragment

class AgentFlowBottomNavActivity : AppCompatActivity() {

    private val binding by lazy { ActivityAgentFlowBottomNavBinding.inflate(layoutInflater) }

    private var currentTabId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        // Set Home as default on launch
        if (savedInstanceState == null) {
            selectTab(binding.homeTabLL)
        }

        setupInsets()
        setupClickListeners()
        setupBackPress()
    }

    private fun setupBackPress() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (currentTabId != R.id.homeTabLL) {
                    // Logic: If on any other tab, clicking back selects Home
                    selectTab(binding.homeTabLL)
                } else {
                    // Logic: If already on Home tab, clicking back kills/closes the app
                    finishAffinity()
                }
            }
        })
    }

    private fun setupClickListeners() {
        binding.homeTabLL.setOnClickListener { selectTab(binding.homeTabLL) }
        binding.newLL.setOnClickListener { selectTab(binding.newLL) }
        binding.vendorLL.setOnClickListener { selectTab(binding.vendorLL) }
        binding.chatLL.setOnClickListener { selectTab(binding.chatLL) }
        binding.profileLL.setOnClickListener { selectTab(binding.profileLL) }
    }

    private fun selectTab(selectedLayout: LinearLayout) {
        // Optimization: Do nothing if the user clicks the tab they are already on
        if (currentTabId == selectedLayout.id) return

        currentTabId = selectedLayout.id
        resetAllTabs()

        val icon = selectedLayout.getChildAt(0) as ImageView
        val text = selectedLayout.getChildAt(1) as TextView
        text.setTextColor(ContextCompat.getColor(this, R.color.light_sky_color))

        val fragment: Fragment = when (selectedLayout.id) {
            R.id.homeTabLL -> {
                icon.setImageResource(R.drawable.ic_home_clicked)
                HomeFragment()
            }
            R.id.newLL -> {
                icon.setImageResource(R.drawable.ic_new_clicked)
                NewFragment()
            }
            R.id.vendorLL -> {
                icon.setImageResource(R.drawable.ic_vendor_clicked)
                VendorFragment()
            }
            R.id.chatLL -> {
                icon.setImageResource(R.drawable.ic_chat_clicked)
                ChatDetailFragment.newInstance(LandingScreenActivity.FLOW_AGENT)
            }
            R.id.profileLL -> {
                icon.setImageResource(R.drawable.ic_profile_clicked)
                ProfileFragment()
            }
            else -> HomeFragment()
        }

        loadFragment(fragment)
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }

    private fun resetAllTabs() {
        val grey = ContextCompat.getColor(this, R.color.grey)

        binding.apply {
            homeIV.setImageResource(R.drawable.ic_home_unclicked)
            (homeTabLL.getChildAt(1) as TextView).setTextColor(grey)

            newIV.setImageResource(R.drawable.ic_new_unclicked)
            (newLL.getChildAt(1) as TextView).setTextColor(grey)

            vendorIV.setImageResource(R.drawable.ic_vendor_unclicked)
            (vendorLL.getChildAt(1) as TextView).setTextColor(grey)

            chatIV.setImageResource(R.drawable.ic_chat_unclicked)
            (chatLL.getChildAt(1) as TextView).setTextColor(grey)

            profileIV.setImageResource(R.drawable.ic_profile_unclicked)
            (profileLL.getChildAt(1) as TextView).setTextColor(grey)
        }
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.main.setPadding(0, 0, 0, systemBars.bottom)
            insets
        }
        ViewCompat.setOnApplyWindowInsetsListener(binding.bottomNavLL) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            if (binding.bottomNavLL.visibility == View.GONE) {
                view.setPadding(0, 0, 0, systemBars.bottom)
            } else {
                view.setPadding(0, 0, 0, 0)
            }
            insets
        }
    }
}
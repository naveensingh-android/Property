package com.app.property.ui.activities.buyerFlow.bottomnav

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
import com.app.property.databinding.ActivityBuyerFlowBottomNavBinding
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.app.property.ui.fragment.bottomTabs.ChatDetailFragment
import com.app.property.ui.fragment.bottomTabs.HomeFragment
import com.app.property.ui.fragment.bottomTabs.NewFragment
import com.app.property.ui.fragment.bottomTabs.ProfileFragment
import com.app.property.ui.fragment.bottomTabs.VendorFragment
import com.app.property.ui.fragment.buyerFlow.BuyersFavouritesFragment
import com.app.property.ui.fragment.buyerFlow.BuyersHomeFragment
import com.app.property.ui.fragment.buyerFlow.BuyersProfileFragment
import com.app.property.ui.fragment.buyerFlow.BuyersSearchFragment

class BuyerFlowBottomNavActivity : AppCompatActivity() {

    // Lazy initialization of View Binding to minimize overhead
    private val binding by lazy {
        ActivityBuyerFlowBottomNavBinding.inflate(layoutInflater)
    }

    private var currentTabId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        // Set Home as default tab on fresh launch
        if (savedInstanceState == null) {
            selectTab(binding.homeTabLL)
        }

        setupInsets()
        setupClicks()
        setupBackPress()
    }

    private fun selectTab(selectedLayout: LinearLayout) {
        // Optimization: Prevent reloading the fragment if already on it
        if (currentTabId == selectedLayout.id) return

        currentTabId = selectedLayout.id
        resetAllTabs()

        val icon = selectedLayout.getChildAt(0) as ImageView
        val text = selectedLayout.getChildAt(1) as TextView
        text.setTextColor(ContextCompat.getColor(this, R.color.light_sky_color))

        val fragment: Fragment = when (selectedLayout.id) {
            R.id.homeTabLL -> {
                icon.setImageResource(R.drawable.ic_home_clicked)
                BuyersHomeFragment()
            }
            R.id.wishlistLL -> {
                icon.setImageResource(R.drawable.ic_wishlist_clicked)
                BuyersFavouritesFragment()
            }
            R.id.searchLL -> {
                icon.setImageResource(R.drawable.ic_search_clicked)
                BuyersSearchFragment()
            }
            R.id.chatLL -> {
                icon.setImageResource(R.drawable.ic_chat_clicked)
                ChatDetailFragment.newInstance(LandingScreenActivity.FLOW_AGENT)
            }
            R.id.profileLL -> {
                icon.setImageResource(R.drawable.ic_profile_clicked)
                BuyersProfileFragment()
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

            wishlistIV.setImageResource(R.drawable.ic_wishlist_unclicked)
            (wishlistLL.getChildAt(1) as TextView).setTextColor(grey)

            searchIV.setImageResource(R.drawable.ic_search_unclicked)
            (searchLL.getChildAt(1) as TextView).setTextColor(grey)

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

    private fun setupClicks() {
        binding.apply {
            homeTabLL.setOnClickListener { selectTab(homeTabLL) }
            wishlistLL.setOnClickListener { selectTab(wishlistLL) }
            searchLL.setOnClickListener { selectTab(searchLL) }
            chatLL.setOnClickListener { selectTab(chatLL) }
            profileLL.setOnClickListener { selectTab(profileLL) }
        }
    }

    private fun setupBackPress() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (currentTabId != R.id.homeTabLL) {
                    // Navigate back to home tab if on another tab
                    selectTab(binding.homeTabLL)
                } else {
                    // Standard exit strategy if already home
                    finishAffinity()
                }
            }
        })
    }
}
package com.app.property.ui.activities.basicAuth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.app.property.R
import com.app.property.databinding.ActivityVendorFlowBottomNavBinding
import com.app.property.databinding.TheLeadFromAlertDialogBinding
import com.app.property.ui.fragment.bottomTabs.ChatDetailFragment
import com.app.property.ui.fragment.bottomTabs.HomeFragment
import com.app.property.ui.fragment.vendorFlow.VendorHomeFragment
import com.app.property.ui.fragment.vendorFlow.VendorProfileFragment
import com.app.property.ui.fragment.vendorFlow.VendorSearchFragment

class VendorFlowBottomNavActivity : AppCompatActivity() {

    private val binding: ActivityVendorFlowBottomNavBinding by lazy {
        ActivityVendorFlowBottomNavBinding.inflate(layoutInflater)
    }

    private var currentTabId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        if (savedInstanceState == null) {
            selectTab(binding.vendorHomeTabLL)
        }

        val shouldShowDialog = intent.getBooleanExtra("SHOW_LEAD_DIALOG", false)
//        if (shouldShowDialog) {
//            showLeadingFromAlertDialog()
//        }
        setupInsets()
        setupClickListeners()
        setupBackPress()
    }


//    private fun showLeadingFromAlertDialog() {
//        val dialogBinding = TheLeadFromAlertDialogBinding.inflate(LayoutInflater.from(this))
//        val builder = AlertDialog.Builder(this, R.style.CustomAlertDialogStyle)
//        builder.setView(dialogBinding.root)
//
//        val dialog = builder.create()
//        dialog.setCancelable(false)
//
//        with(dialogBinding) {
//            agentCL.setOnClickListener { dialog.dismiss() }
//            sellerCL.setOnClickListener { dialog.dismiss() }
//            cancelIV.setOnClickListener { dialog.dismiss() }
//        }
//
//        dialog.show()
//
//        // --- APPLY HEAVY DIM EFFECT HERE ---
//        dialog.window?.apply {
//            // This ensures the dim flag is active
//            addFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND)
//
//            // 0.0 is transparent, 1.0 is completely black.
//            // 0.7 to 0.8 usually matches the "heavy blur" look in design mocks.
//            attributes?.dimAmount = 0.7f
//        }
//    }


    private fun setupClickListeners() {
        binding.vendorHomeTabLL.setOnClickListener { selectTab(binding.vendorHomeTabLL) }
        binding.vendorSearchTabLL.setOnClickListener { selectTab(binding.vendorSearchTabLL) }
        binding.vendorChatLL.setOnClickListener { selectTab(binding.vendorChatLL) }
        binding.vendorProfileLL.setOnClickListener { selectTab(binding.vendorProfileLL) }

    }

    private fun selectTab(selectedLayout: LinearLayout) {
        if (currentTabId == selectedLayout.id) return

        currentTabId = selectedLayout.id
        resetAllTabs()

        val icon = selectedLayout.getChildAt(0) as ImageView
        val text = selectedLayout.getChildAt(1) as TextView
        text.setTextColor(ContextCompat.getColor(this, R.color.light_sky_color))

        val fragment: Fragment = when (selectedLayout.id) {
            R.id.vendorHomeTabLL -> {
                icon.setImageResource(R.drawable.ic_home_clicked)
                VendorHomeFragment()
            }

            R.id.vendorSearchTabLL -> {
                icon.setImageResource(R.drawable.ic_search_clicked)
                VendorSearchFragment()
            }

            R.id.vendorChatLL -> {
                icon.setImageResource(R.drawable.ic_chat_clicked)
                ChatDetailFragment.newInstance(LandingScreenActivity.FLOW_VENDOR)
            }

            R.id.vendorProfileLL -> {
                icon.setImageResource(R.drawable.ic_profile_clicked)
                VendorProfileFragment()
            }

            else -> HomeFragment()
        }

        loadFragment(fragment)
    }

    private fun setupBackPress() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (currentTabId != R.id.vendorHomeTabLL) {
                    selectTab(binding.vendorHomeTabLL)
                } else {
                    finishAffinity()
                }
            }
        })
    }


    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.vendorContainer, fragment)
            .commit()
    }


    private fun resetAllTabs() {
        val grey = ContextCompat.getColor(this, R.color.grey)

        binding.apply {
            vendorHomeIV.setImageResource(R.drawable.ic_home_unclicked)
            (vendorHomeTabLL.getChildAt(1) as TextView).setTextColor(grey)

            vendorSearchIV.setImageResource(R.drawable.ic_search_unclicked)
            (vendorSearchTabLL.getChildAt(1) as TextView).setTextColor(grey)

            vendorChatIV.setImageResource(R.drawable.ic_chat_unclicked)
            (vendorChatLL.getChildAt(1) as TextView).setTextColor(grey)

            vendorProfileIV.setImageResource(R.drawable.ic_profile_unclicked)
            (vendorProfileLL.getChildAt(1) as TextView).setTextColor(grey)
        }
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.main.setPadding(0, 0, 0, systemBars.bottom)
            insets
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.vendorBottomNavLL) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            if (binding.vendorBottomNavLL.visibility == View.GONE) {
                view.setPadding(0, 0, 0, systemBars.bottom)
            } else {
                view.setPadding(0, 0, 0, 0)
            }
            insets
        }
    }


}
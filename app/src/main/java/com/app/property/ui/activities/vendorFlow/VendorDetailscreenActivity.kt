package com.app.property.ui.activities.vendorFlow

import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.VendorDetailViewPagerAdapter
import com.app.property.databinding.ActivityVendorDetailscreenBinding
import com.app.property.databinding.BottomsheetSendQuotationBinding
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showBottomSheetDialog1
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class VendorDetailscreenActivity : AppCompatActivity() {

    private val binding: ActivityVendorDetailscreenBinding by lazy {
        ActivityVendorDetailscreenBinding.inflate(layoutInflater)
    }

    private val pagerAdapter by lazy { VendorDetailViewPagerAdapter() }

    // Retrieve the property name passed from the previous fragment/activity
    private val propertyName: String by lazy {
        intent.getStringExtra("PROPERTY_NAME") ?: "Property Detail"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupClicks()
        setupViewPager()
    }


    private fun showQuotationBottomSheet(name: String) {
        showBottomSheetDialog1(
            this,
            BottomsheetSendQuotationBinding::inflate
        ) { sheetBinding, dialog ->
            sheetBinding.apply {
                cancelIV.setSafeOnClickListener {
                    dialog.dismiss()
                }
                submitTV.setSafeOnClickListener {
                    dialog.dismiss()
                }
            }
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setSafeOnClickListener { finish() }

        sendQuotationTV.setSafeOnClickListener {
            showQuotationBottomSheet(propertyName)
        }
    }

    private fun setupViewPager() = with(binding) {
        viewPager.adapter = pagerAdapter

        // Dummy data for the pager
        val images = listOf(
            R.drawable.ic_property_im,
            R.drawable.ic_property_im,
            R.drawable.ic_property_im,
            R.drawable.ic_property_im
        )
        pagerAdapter.submitList(images)

        // Attach TabLayout to ViewPager2
        TabLayoutMediator(tabLayoutIndicator, viewPager) { tab, _ ->
            tab.view.setPadding(0, 0, 0, 0)
        }.attach()

        val tabsContainer = tabLayoutIndicator.getChildAt(0) as ViewGroup
        val activeWidth = resources.getDimensionPixelSize(com.intuit.sdp.R.dimen._35sdp)
        val inactiveWidth = resources.getDimensionPixelSize(com.intuit.sdp.R.dimen._17sdp)
        val gap = resources.getDimensionPixelSize(com.intuit.sdp.R.dimen._4sdp)

        // Initialize indicator widths and margins
        for (i in 0 until tabsContainer.childCount) {
            val tabView = tabsContainer.getChildAt(i)
            val params = tabView.layoutParams as ViewGroup.MarginLayoutParams

            params.setMargins(gap, 0, gap, 0)
            params.width = if (i == 0) activeWidth else inactiveWidth

            tabView.layoutParams = params
            tabView.requestLayout()
        }

        tabLayoutIndicator.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.view?.let { view ->
                    val p = view.layoutParams as ViewGroup.MarginLayoutParams
                    p.width = activeWidth
                    view.layoutParams = p
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {
                tab?.view?.let { view ->
                    val p = view.layoutParams as ViewGroup.MarginLayoutParams
                    p.width = inactiveWidth
                    view.layoutParams = p
                }
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }
}
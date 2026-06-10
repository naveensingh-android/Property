package com.app.property.ui.activities.buyerFlow.setting

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.SettingsAdapter
import com.app.property.dataModel.SettingsItem
import com.app.property.databinding.ActivityBuyerSettingBinding
import com.app.property.databinding.DeleteAccountBottomsheetBinding
import com.app.property.databinding.LogoutBottomsheetBinding
import com.app.property.ui.activities.AboutUsActivity
import com.app.property.ui.activities.ContactUsActivity
import com.app.property.ui.activities.PrivacyPolicyActivity
import com.app.property.ui.activities.TermsConditionActivity
import com.app.property.ui.activities.basicAuth.ChangePasswordActivity
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.app.property.ui.activities.buyerFlow.VendorRequestsActivity
import com.app.property.ui.activities.buyerFlow.notifications.NotificationPreferencesActivity
import com.google.android.material.bottomsheet.BottomSheetDialog

class BuyerSettingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBuyerSettingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBuyerSettingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        setClicks()

        val settingsList = listOf(
            SettingsItem(1, "Vendor Requests", R.drawable.ic_vendor_request_icon),
            SettingsItem(2, "Notification Preferences", R.drawable.ic_notification_preferences),
            SettingsItem(3, "Changes Password", R.drawable.ic_change_password),
            SettingsItem(4, "Contact Us", R.drawable.ic_contact_us),
            SettingsItem(5, "About Us", R.drawable.ic_about_us_img),
            SettingsItem(6, "Terms & Conditions", R.drawable.ic_terms_condition),
            SettingsItem(7, "Privacy Policy", R.drawable.ic_privacy_policy),
            SettingsItem(8, "Delete Account", R.drawable.ic_delete_account),
            SettingsItem(9, "Logout", R.drawable.ic_logout_img),

            )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        binding.recyclerView.adapter = SettingsAdapter(settingsList) { position, item ->
            when (position) {
                0 -> {
                    val intent = Intent(this, VendorRequestsActivity::class.java)
                    startActivity(intent)
                }
                1 -> {
                    val intent = Intent(this, NotificationPreferencesActivity::class.java)
                    startActivity(intent)
                }
                2 -> {
                    val intent = Intent(this, ChangePasswordActivity::class.java)
                    startActivity(intent)
                }
                3 -> {
                val intent = Intent(this, ContactUsActivity::class.java)
                startActivity(intent)
            }
                4 -> {
                val intent = Intent(this, AboutUsActivity::class.java)
                startActivity(intent)
            }
                5 -> {
                val intent = Intent(this, TermsConditionActivity::class.java)
                startActivity(intent)
            }
                6 -> {
                val intent = Intent(this, PrivacyPolicyActivity::class.java)
                startActivity(intent)
            }
                7 -> {
                    showDeleteAccountBottomSheet()
                }
                8 -> {
                    showLogoutBottomSheet()

                }
            }
        }
    }

    private fun setClicks() {
        binding.apply {

            binding.backIV.setOnClickListener {
                finish()
            }

            // Track states (you could also save these in SharedPreferences)
            var isVendorOn = true
            var isBuyerOn = true

            switchToVendorSwitch.setOnClickListener {
                isVendorOn = !isVendorOn
                val res = if (isVendorOn) R.drawable.ic_green_switch_img else R.drawable.ic_switch_toggle_off
                switchToVendorSwitch.setImageResource(res)
            }

            switchToBuyerSwitch.setOnClickListener {
                isBuyerOn = !isBuyerOn
                val res = if (isBuyerOn) R.drawable.ic_green_switch_img else R.drawable.ic_switch_toggle_off
                switchToBuyerSwitch.setImageResource(res)
            }
        }
    }
    private fun showDeleteAccountBottomSheet() {

        val bottomBinding =
            DeleteAccountBottomsheetBinding.inflate(LayoutInflater.from(this))

        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        dialog.setContentView(bottomBinding.root)

        bottomBinding.deleteAccountTV.setOnClickListener {
            val intent = Intent(this, LandingScreenActivity::class.java)
            startActivity(intent)
            dialog.dismiss()
        }
        bottomBinding.cancelTV.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()
    }

    private fun showLogoutBottomSheet() {

        val bottomBinding =
            LogoutBottomsheetBinding.inflate(LayoutInflater.from(this))

        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        dialog.setContentView(bottomBinding.root)

        bottomBinding.logoutTV.setOnClickListener {

            val intent = Intent(this, LandingScreenActivity::class.java)
            startActivity(intent)

            dialog.dismiss()
        }

        bottomBinding.cancelTV.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }
}
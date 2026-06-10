package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivitySettingsBinding
import com.app.property.databinding.DeleteAccountBottomsheetBinding
import com.app.property.databinding.LogoutBottomsheetBinding
import com.app.property.ui.activities.basicAuth.ChangePasswordActivity
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.google.android.material.bottomsheet.BottomSheetDialog


class SettingsActivity : AppCompatActivity() {

    private val binding: ActivitySettingsBinding by lazy {
        ActivitySettingsBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        updateSwitchStates(isVendorSelected = true)
        setupClicks()
    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }

        switchToVendorSwitch.setOnClickListener {
            updateSwitchStates(isVendorSelected = true)
        }
        switchToVendorCL.setOnClickListener {
            updateSwitchStates(isVendorSelected = true)
        }

        switchToBuyerSwitch.setOnClickListener {
            updateSwitchStates(isVendorSelected = false)
        }
        switchToBuyerCL.setOnClickListener {
            updateSwitchStates(isVendorSelected = false)
        }

        deleteAccountCL.setOnClickListener {
            showDeleteAccountBottomSheet()
        }

        logoutCL.setOnClickListener {
            showLogoutBottomSheet()
        }

        manageSubscriptionCL.setOnClickListener {
            val intent = Intent(this@SettingsActivity , ManageSubscriptionActivity::class.java)
            startActivity(intent)
        }

        changePasswordCL.setOnClickListener {
            val intent = Intent(this@SettingsActivity , ChangePasswordActivity::class.java)
            startActivity(intent)
        }

        contactUsCL.setOnClickListener {
            val intent = Intent(this@SettingsActivity , ContactUsActivity::class.java)
            startActivity(intent)
        }

        aboutUsCL.setOnClickListener {
            val intent = Intent(this@SettingsActivity , AboutUsActivity::class.java)
            startActivity(intent)
        }
        termsConditionCL.setOnClickListener {
            val intent = Intent(this@SettingsActivity , TermsConditionActivity::class.java)
            startActivity(intent)
        }
        privacyPolicyCL.setOnClickListener {
            val intent = Intent(this@SettingsActivity , PrivacyPolicyActivity::class.java)
            startActivity(intent)
        }

    }

    private fun updateSwitchStates(isVendorSelected: Boolean) = with(binding) {
        if (isVendorSelected) {
            switchToVendorSwitch.setImageResource(R.drawable.ic_green_switch_img)
            switchToBuyerSwitch.setImageResource(R.drawable.ic_white_switch_img)

        } else {
            switchToVendorSwitch.setImageResource(R.drawable.ic_white_switch_img)
            switchToBuyerSwitch.setImageResource(R.drawable.ic_green_switch_img)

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
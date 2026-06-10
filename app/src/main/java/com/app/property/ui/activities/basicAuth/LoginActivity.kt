package com.app.property.ui.activities.basicAuth

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.adapter.buyerFlowAdapter.AirnbDetailAdapter
import com.app.property.databinding.ActivityLoginBinding
import com.app.property.ui.activities.AgentCommentsActivity
import com.app.property.ui.activities.ComparePropertyImageActivity
import com.app.property.ui.activities.buyerFlow.HidePropertiesActivity
import com.app.property.ui.activities.PendingTourRequestsActivity
import com.app.property.ui.activities.PropertyImagesActivity
import com.app.property.ui.activities.PropertyTourRequestActivity
import com.app.property.ui.activities.RatingReviewsActivity
import com.app.property.ui.activities.RequestServiceActivity
import com.app.property.ui.activities.YourListedPropertiesDetailRentalActivity
import com.app.property.ui.activities.YourListedPropertiesViewActivity
import com.app.property.ui.activities.buyerFlow.AddChecklistActivity
import com.app.property.ui.activities.buyerFlow.AddHomeMaintenancePlannerActivity
import com.app.property.ui.activities.buyerFlow.AfterClickFeaturesActivity
import com.app.property.ui.activities.buyerFlow.AirbnbActivity
import com.app.property.ui.activities.buyerFlow.AirbnbDetailActivity
import com.app.property.ui.activities.buyerFlow.BuyPropertiesDetailActivity
import com.app.property.ui.activities.buyerFlow.ChecklistActivity
import com.app.property.ui.activities.buyerFlow.ComparedPropertiesActivity
import com.app.property.ui.activities.buyerFlow.GetHomeProtectionNowActivity
import com.app.property.ui.activities.buyerFlow.HomeOwnerDetailsActivity
import com.app.property.ui.activities.buyerFlow.MyPropertiesActivity
import com.app.property.ui.activities.buyerFlow.PostPropertyActivity
import com.app.property.ui.activities.buyerFlow.PostPurchaseHomeownerActivity
import com.app.property.ui.activities.buyerFlow.PropertiesComparisonFullViewActivity
import com.app.property.ui.activities.buyerFlow.TrackMyPropertyActivity
import com.app.property.ui.activities.buyerFlow.TrackYourHomeValueActivity
import com.app.property.ui.activities.buyerFlow.UtilityFinancePaymentsActivity
import com.app.property.ui.activities.buyerFlow.VendorRequestsActivity
import com.app.property.ui.activities.buyerFlow.bottomnav.BuyerFlowBottomNavActivity
import com.app.property.ui.activities.buyerFlow.buyPropertiesDetail.BuyersPropertyDetailActivity
import com.app.property.ui.activities.vendorFlow.PortfolioActivity
import com.app.property.ui.activities.vendorFlow.VendorEditProfileActivity
import com.app.property.ui.activities.vendorFlow.VendorsProfileActivity
import com.app.property.utils.setSafeOnClickListener
import kotlin.jvm.java


class LoginActivity : AppCompatActivity() {

    private val binding: ActivityLoginBinding by lazy {
        ActivityLoginBinding.inflate(layoutInflater)
    }

    private var isPasswordVisible = false
    private var isRememberChecked = false
    private var currentFlow: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        currentFlow = intent.getStringExtra(LandingScreenActivity.EXTRA_FLOW_TYPE)
        setupClicks()
    }

    private fun setupClicks() = with(binding) {

        logIn.setSafeOnClickListener {
            val intent = Intent(this@LoginActivity , YourListedPropertiesViewActivity::class.java)
            startActivity(intent)
        }

        eyeIV.setOnClickListener {

            if (isPasswordVisible) {
                passwordET.transformationMethod = PasswordTransformationMethod.getInstance()
                eyeIV.setImageResource(R.drawable.ic_hide)
                isPasswordVisible = false
            } else {
                passwordET.transformationMethod = HideReturnsTransformationMethod.getInstance()
                eyeIV.setImageResource(R.drawable.ic_see_pass)
                isPasswordVisible = true
            }
            passwordET.setSelection(passwordET.text.length)
        }

        checkBoxIV.setOnClickListener {
            isRememberChecked = !isRememberChecked
            checkBoxIV.setImageResource(if (isRememberChecked) R.drawable.ic_uncheck_circular else R.drawable.ic_uncheck_circular_box)
        }

        logInTV.setOnClickListener {

            when (currentFlow) {

                LandingScreenActivity.FLOW_AGENT -> {
                    startActivity(
                        Intent(this@LoginActivity, AgentFlowBottomNavActivity::class.java)
                    )
                }

                LandingScreenActivity.FLOW_VENDOR -> {
                    val intent = Intent(
                        this@LoginActivity,
                        VendorFlowBottomNavActivity::class.java
                    )
                    intent.putExtra("SHOW_LEAD_DIALOG", true)
                    startActivity(intent)
                }

                LandingScreenActivity.FLOW_BUYER -> {
                    startActivity(
                        Intent(this@LoginActivity, BuyerFlowBottomNavActivity::class.java)
                    )
                }
            }

            finish()
        }

        backIV.setOnClickListener { finish() }

        signUpTV.setOnClickListener {
            val intent = Intent(this@LoginActivity, SignUpBasicinfoActivity::class.java)
            intent.putExtra(LandingScreenActivity.EXTRA_FLOW_TYPE, currentFlow)
            startActivity(intent)
        }

        forgotPassTV.setOnClickListener {
            startActivity(Intent(this@LoginActivity, ForgotPasswordActivity::class.java))
        }
    }
}
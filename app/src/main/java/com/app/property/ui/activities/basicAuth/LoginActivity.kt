package com.app.property.ui.activities.basicAuth

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivityLoginBinding
import com.app.property.ui.activities.buyerFlow.HidePropertiesActivity
import com.app.property.ui.activities.PendingTourRequestsActivity
import com.app.property.ui.activities.PropertyImagesActivity
import com.app.property.ui.activities.PropertyTourRequestActivity
import com.app.property.ui.activities.RatingReviewsActivity
import com.app.property.ui.activities.RequestServiceActivity
import com.app.property.ui.activities.YourListedPropertiesDetailRentalActivity
import com.app.property.ui.activities.buyerFlow.AddChecklistActivity
import com.app.property.ui.activities.buyerFlow.AddHomeMaintenancePlannerActivity
import com.app.property.ui.activities.buyerFlow.ChecklistActivity
import com.app.property.ui.activities.buyerFlow.ComparedPropertiesActivity
import com.app.property.ui.activities.buyerFlow.MyPropertiesActivity
import com.app.property.ui.activities.buyerFlow.TrackMyPropertyActivity
import com.app.property.ui.activities.vendorFlow.PortfolioActivity
import com.app.property.ui.activities.vendorFlow.VendorEditProfileActivity
import com.app.property.utils.setSafeOnClickListener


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
            val intent = Intent(this@LoginActivity , AddHomeMaintenancePlannerActivity::class.java)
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
            if (currentFlow == LandingScreenActivity.FLOW_VENDOR) {
                val intent = Intent(this@LoginActivity, VendorFlowBottomNavActivity::class.java)
                intent.putExtra("SHOW_LEAD_DIALOG", true)
                startActivity(intent)
            } else {
                startActivity(Intent(this@LoginActivity, AgentFlowBottomNavActivity::class.java))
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
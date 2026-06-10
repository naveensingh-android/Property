package com.app.property.ui.activities.basicAuth

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivitySignUpBasicinfoBinding
import com.app.property.ui.activities.OnboardingBuyersQuestionnaireActivity
import com.app.property.ui.activities.vendorFlow.VendorSignUpProfessionalInfoActivity
import com.app.property.ui.activities.basicAuth.LandingScreenActivity.Companion.EXTRA_FLOW_TYPE
import com.app.property.ui.activities.basicAuth.LandingScreenActivity.Companion.FLOW_VENDOR

class SignUpBasicinfoActivity : AppCompatActivity() {

    private val binding: ActivitySignUpBasicinfoBinding by lazy {
        ActivitySignUpBasicinfoBinding.inflate(layoutInflater)
    }

    private var currentFlow: String? = null

    // ✅ Track state
    private var isPasswordVisible = false
    private var isConfirmPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        currentFlow = intent.getStringExtra(EXTRA_FLOW_TYPE)

        setupClicks()
        setupPasswordToggle() // 👈 IMPORTANT
    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }

        continueTV.setOnClickListener {

            val destination = when (currentFlow) {

                LandingScreenActivity.FLOW_BUYER -> {
                    OnboardingBuyersQuestionnaireActivity::class.java
                }

                FLOW_VENDOR -> {
                    VendorSignUpProfessionalInfoActivity::class.java
                }

                else -> {
                    SignUpProfessionalInfoActivity::class.java
                }
            }

            val intent = Intent(this@SignUpBasicinfoActivity, destination)
            intent.putExtra(EXTRA_FLOW_TYPE, currentFlow)
            startActivity(intent)
        }
        loginTV.setOnClickListener {
            navigateToLogin(FLOW_VENDOR)
        }
    }

    private fun setupPasswordToggle() = with(binding) {

        passwordEyeIV.setOnClickListener {
            isPasswordVisible = !isPasswordVisible

            if (isPasswordVisible) {
                passwordET.transformationMethod = HideReturnsTransformationMethod.getInstance()
                passwordEyeIV.setImageResource(R.drawable.ic_see_pass) // 👁️ open eye
            } else {
                passwordET.transformationMethod = PasswordTransformationMethod.getInstance()
                passwordEyeIV.setImageResource(R.drawable.ic_hide) // 🙈 closed eye
            }

            passwordET.setSelection(passwordET.text.length)
        }

        confirmPasswordEyeIV.setOnClickListener {
            isConfirmPasswordVisible = !isConfirmPasswordVisible

            if (isConfirmPasswordVisible) {
                confirmPasswordET.transformationMethod = HideReturnsTransformationMethod.getInstance()
                confirmPasswordEyeIV.setImageResource(R.drawable.ic_see_pass)
            } else {
                confirmPasswordET.transformationMethod = PasswordTransformationMethod.getInstance()
                confirmPasswordEyeIV.setImageResource(R.drawable.ic_hide)
            }

            confirmPasswordET.setSelection(confirmPasswordET.text.length)
        }
    }

    private fun navigateToLogin(flowType: String) {
        val intent = Intent(this, LoginActivity::class.java)
        intent.putExtra(EXTRA_FLOW_TYPE, flowType)
        startActivity(intent)
    }
}
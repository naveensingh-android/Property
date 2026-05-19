package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivitySignUpSubscriptionPlanBinding

class SignUpSubscriptionPlanActivity : AppCompatActivity() {

    private val binding: ActivitySignUpSubscriptionPlanBinding by lazy {
        ActivitySignUpSubscriptionPlanBinding.inflate(layoutInflater)
    }

    private var isChecked = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupDefaultSelection()
        setupClicks()
        setupTermsToggle()
    }


    private fun setupTermsToggle() = with(binding) {

        checkbox.setImageResource(R.drawable.ic_circle_unselected)

        termsConditionCL.setOnClickListener {
            isChecked = !isChecked

            if (isChecked) {
                checkbox.setImageResource(R.drawable.ic_terms_check)
            } else {
                checkbox.setImageResource(R.drawable.ic_circle_unselected)
            }
        }
    }

    private fun setupDefaultSelection() {
        selectPlan("FREE")
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener { finish() }

        freePlanCL.setOnClickListener { selectPlan("FREE") }
        monthlyPlanCL.setOnClickListener { selectPlan("MONTHLY") }
        yearlyPlanCL.setOnClickListener { selectPlan("YEARLY") }

        signUpTV.setOnClickListener {
            startActivity(Intent(this@SignUpSubscriptionPlanActivity, OnboardingQuestionnaireActivity::class.java))
        }
    }

    private fun selectPlan(plan: String) = with(binding) {
        freeCheckIV.setImageResource(R.drawable.ic_circle_unselected)
        monthlyPlanIV.setImageResource(R.drawable.ic_circle_unselected)
        yearlyPlanIV.setImageResource(R.drawable.ic_circle_unselected)

        when (plan) {
            "FREE" -> {
                freeCheckIV.setImageResource(R.drawable.ic_circle_selected)
                updateWhatIncluded(isPaid = false)
            }
            "MONTHLY", "YEARLY" -> {
                if (plan == "MONTHLY") monthlyPlanIV.setImageResource(R.drawable.ic_circle_selected)
                else yearlyPlanIV.setImageResource(R.drawable.ic_circle_selected)

                updateWhatIncluded(isPaid = true)
            }
        }
    }

    private fun updateWhatIncluded(isPaid: Boolean) = with(binding) {
        if (isPaid) {
            rightIcon1.setImageResource(R.drawable.ic_right_icon)
            createManageTV.text = "Unlimited property listings"

            rightIcon2.setImageResource(R.drawable.ic_right_icon)
            viewBasicTV.text = "Verified Agent badge"

            rightIcon3.setImageResource(R.drawable.ic_right_icon)
            limitedChatTV.text = "Custom pre-written responses"

            blockIcon4.setImageResource(R.drawable.ic_right_icon)
            accessBuyerTV.text = "Lead management tools"

            blockIcon5.setImageResource(R.drawable.ic_right_icon)
            noVerifyAgentTV.text = "Personalized support from admin team"

            blockIcon6.setImageResource(R.drawable.ic_right_icon)
            feedBackRatingTV.text = "Can comment on building profiles"
        } else {
            rightIcon1.setImageResource(R.drawable.ic_right_icon)
            createManageTV.text = "Create and manage your agent profile"

            rightIcon2.setImageResource(R.drawable.ic_right_icon)
            viewBasicTV.text = "View basic building information"

            rightIcon3.setImageResource(R.drawable.ic_right_icon)
            limitedChatTV.text = "No limited chats with buyers"

            blockIcon4.setImageResource(R.drawable.ic_block)
            accessBuyerTV.text = "No access to buyer search history"

            blockIcon5.setImageResource(R.drawable.ic_block)
            noVerifyAgentTV.text = "No verified agent badge"

            blockIcon6.setImageResource(R.drawable.ic_block)
            feedBackRatingTV.text = "No feedback or rating visibility"
        }
    }
}
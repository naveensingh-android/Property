package com.app.property.ui.activities.basicAuth

import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivityChangePasswordBinding
import com.app.property.utils.setSafeOnClickListener

class ChangePasswordActivity : AppCompatActivity() {

    private val binding: ActivityChangePasswordBinding by lazy {
        ActivityChangePasswordBinding.inflate(layoutInflater)
    }

    private var isOldPasswordVisible = false
    private var isNewPasswordVisible = false
    private var isConfirmPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupClicks()
        setupPasswordToggle()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        updatePasswordTV.setSafeOnClickListener {
            finish()
        }
    }

    private fun setupPasswordToggle() = with(binding) {

        oldPasswordEyeIV.setOnClickListener {
            isOldPasswordVisible = !isOldPasswordVisible
            togglePassword(oldPasswordET, oldPasswordEyeIV, isOldPasswordVisible)
        }

        newPasswordIV.setOnClickListener {
            isNewPasswordVisible = !isNewPasswordVisible
            togglePassword(newPasswordET, newPasswordIV, isNewPasswordVisible)
        }

        confirmPasswordIV.setOnClickListener {
            isConfirmPasswordVisible = !isConfirmPasswordVisible
            togglePassword(confirmPasswordET, confirmPasswordIV, isConfirmPasswordVisible)
        }
    }

    private fun togglePassword(
        editText: EditText,
        imageView: ImageView,
        isVisible: Boolean
    ) {
        if (isVisible) {
            editText.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD

            imageView.setImageResource(R.drawable.ic_see_pass)
        } else {
            editText.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD

            imageView.setImageResource(R.drawable.ic_hide)
        }

        editText.setSelection(editText.text.length)
    }
}
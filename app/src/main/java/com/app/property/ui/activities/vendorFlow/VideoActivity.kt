package com.app.property.ui.activities.vendorFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityVideoBinding
import com.app.property.databinding.DeleteImageAlertDialogBinding
import com.app.property.databinding.DeleteImageAlertDialogBinding.inflate
import com.app.property.databinding.DeleteVideoBottomsheetBinding
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showBottomSheetDialog1

class VideoActivity : AppCompatActivity() {

    private val binding: ActivityVideoBinding by lazy {
        ActivityVideoBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupClicks()
    }

    private fun setupClicks() {
        with(binding) {

            backIV.setOnClickListener {
                finish()
            }
            deleteVideoTV.setSafeOnClickListener {
                showDeleteVideoBottomSheet()
            }

        }
    }

    private fun showDeleteVideoBottomSheet() {
        showBottomSheetDialog1(
            this,
            DeleteVideoBottomsheetBinding::inflate
        ) { sheetBinding, dialog ->

            sheetBinding.cancelTV.setSafeOnClickListener {
                dialog.dismiss()
            }

            sheetBinding.deleteTV.setSafeOnClickListener {
                dialog.dismiss()
            }
        }
    }


}
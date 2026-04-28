package com.app.property.ui.activities.vendorFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityImageBinding
import com.app.property.databinding.BottomsheetSendQuotationBinding
import com.app.property.databinding.BottomsheetSendQuotationBinding.inflate
import com.app.property.databinding.DeleteImageAlertDialogBinding
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showBottomSheetDialog1

class ImageActivity : AppCompatActivity() {

    private val binding: ActivityImageBinding by lazy {
        ActivityImageBinding.inflate(layoutInflater)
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
            deleteImageTV.setSafeOnClickListener {
                showDeleteImageBottomSheet()
            }
        }
    }

    private fun showDeleteImageBottomSheet() {
        showBottomSheetDialog1(
            this,
            DeleteImageAlertDialogBinding::inflate
        ) { sheetBinding, dialog ->
            sheetBinding.apply {
                cancelTV.setSafeOnClickListener {
                    dialog.dismiss()
                }
                deleteTV.setSafeOnClickListener {
                    dialog.dismiss()
                }
            }
        }
    }

}
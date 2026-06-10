package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.R
import com.app.property.databinding.ActivityNearbyPropertiesMapViewBinding
import com.app.property.databinding.BottomsheetAiRedesignDescriptionBinding
import com.app.property.databinding.BottomsheetNearbyPropertiesMapSelectedPropertyBinding
import com.app.property.utils.setSafeOnClickListener
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog

class NearbyPropertiesMapViewActivity : AppCompatActivity() {

    private val binding: ActivityNearbyPropertiesMapViewBinding by lazy {
        ActivityNearbyPropertiesMapViewBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(binding.root)
        setupClicks()
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        listCL.setSafeOnClickListener {
            val intent = Intent(
                this@NearbyPropertiesMapViewActivity,
                NearbyPropertiesListActivity::class.java
            )
            startActivity(intent)
        }
        mapIV.setSafeOnClickListener {
            openLocationBottomSheet()
        }
    }

    private fun openLocationBottomSheet() {
        val bottomBinding =
            BottomsheetNearbyPropertiesMapSelectedPropertyBinding.inflate(layoutInflater)

        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        dialog.setContentView(bottomBinding.root)

        bottomBinding.root.setSafeOnClickListener {
            dialog.dismiss()

            val intent = Intent(
                this@NearbyPropertiesMapViewActivity,
                OthersAgentViewDetailActivity::class.java
            )
            startActivity(intent)
        }

        dialog.setOnShowListener {
            val bottomSheet =
                dialog.findViewById<FrameLayout>(
                    com.google.android.material.R.id.design_bottom_sheet
                )

            bottomSheet?.apply {
                setBackgroundColor(android.graphics.Color.TRANSPARENT)

                val behavior = BottomSheetBehavior.from(this)
                behavior.state = BottomSheetBehavior.STATE_EXPANDED
            }
        }

        dialog.show()
    }
}
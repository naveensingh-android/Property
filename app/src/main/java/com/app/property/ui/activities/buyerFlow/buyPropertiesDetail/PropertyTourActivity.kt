package com.app.property.ui.activities.buyerFlow.buyPropertiesDetail

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityPropertyTourBinding
import com.app.property.databinding.TourRequestSubmittedPopupBinding
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity

class PropertyTourActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPropertyTourBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPropertyTourBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
        setClicks()

    }

    private fun showTourRequestDialog() {
        val binding = TourRequestSubmittedPopupBinding.inflate(layoutInflater)

        val dialog = AlertDialog.Builder(this)
            .setView(binding.root)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        binding.doneTV.setOnClickListener {
            startActivity(
                Intent(
                    this@PropertyTourActivity,
                    TourDetailPageActivity::class.java
                )
            )
            dialog.dismiss()
        }

        dialog.show()

        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(), // 90% width
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
    private fun setClicks(){
        binding.apply {
            sendRequestTV.setOnClickListener {
                showTourRequestDialog()
            }
        }
        binding.backIV.setOnClickListener {
            finish()
        }
    }
}
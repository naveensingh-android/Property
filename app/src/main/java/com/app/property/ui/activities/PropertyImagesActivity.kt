package com.app.property.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.ThumbnailAdapter
import com.app.property.databinding.ActivityPropertyImagesBinding
import com.app.property.databinding.BottomsheetAiRedesignDescriptionBinding
import com.google.android.material.bottomsheet.BottomSheetDialog

class PropertyImagesActivity : AppCompatActivity() {

    private val binding: ActivityPropertyImagesBinding by lazy {
        ActivityPropertyImagesBinding.inflate(layoutInflater)
    }

    private lateinit var thumbnailAdapter: ThumbnailAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() {
        thumbnailAdapter = ThumbnailAdapter { imageRes, imageIndex ->
            // Update Main Image
            binding.mainPropertyIV.setImageResource(imageRes)
            // Update Count Text
            binding.countTV.text = "Image ($imageIndex/5)"
        }

        binding.thumbnailRV.apply {
            layoutManager = LinearLayoutManager(this@PropertyImagesActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = thumbnailAdapter
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        redesignBtn.setOnClickListener {
            openDescriptionBottomSheet()
        }
    }

    private fun openDescriptionBottomSheet() {

        val bottomBinding =
            BottomsheetAiRedesignDescriptionBinding.inflate(LayoutInflater.from(this))

        val dialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        dialog.setContentView(bottomBinding.root)

        bottomBinding.aiRedesignCL.setOnClickListener {
            val intent = Intent(this, ComparePropertyImageActivity::class.java)
            startActivity(intent)
            dialog.dismiss()
        }
        bottomBinding.cancelIV.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()
    }

}
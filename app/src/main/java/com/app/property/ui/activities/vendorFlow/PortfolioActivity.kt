package com.app.property.ui.activities.vendorFlow

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.ImageAdapter
import com.app.property.adapter.agentFlowAdapter.VideoAdapter
import com.app.property.databinding.ActivityPortfolioBinding
import com.app.property.utils.setSafeOnClickListener

class PortfolioActivity : AppCompatActivity() {

    private val binding: ActivityPortfolioBinding by lazy {
        ActivityPortfolioBinding.inflate(layoutInflater)
    }
    private var isVideoTabSelected = false

    private val imageAdapter by lazy {
        ImageAdapter { imageData ->
            val intent = Intent(this, ImageActivity::class.java)
            intent.putExtra("IMAGE_DATA", imageData)
            startActivity(intent)
        }
    }

    private val videoAdapter by lazy {
        VideoAdapter { videoData ->
            val intent = Intent(this, VideoActivity::class.java)
            intent.putExtra("VIDEO_DATA", videoData)
            startActivity(intent)
        }
    }

    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
        }
        else {
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerViews()
        setupClicks()
        showImages()
    }

    private fun setupRecyclerViews() = with(binding) {
        imageRV.layoutManager = GridLayoutManager(this@PortfolioActivity, 3)
        imageRV.adapter = imageAdapter

        // Submitting real dummy data strings
        imageAdapter.submitList(listOf("img1", "img2", "img3", "img4"))

        videoRV.layoutManager = GridLayoutManager(this@PortfolioActivity, 3)
        videoRV.adapter = videoAdapter
        videoAdapter.submitList(listOf("vid1", "vid2", "vid3", "vid4"))
    }

    private fun setupClicks() = with(binding) {
        backIV.setSafeOnClickListener { finish() }

        imagesTV.setOnClickListener { showImages() }
        videosTV.setOnClickListener { showVideos() }

        uploadTV.setSafeOnClickListener {
            openGallery()
        }

    }

    private fun openGallery() {
        val mediaType = if (isVideoTabSelected) {
            ActivityResultContracts.PickVisualMedia.VideoOnly
        } else {
            ActivityResultContracts.PickVisualMedia.ImageOnly
        }
        pickMedia.launch(PickVisualMediaRequest(mediaType))
    }

    private fun showImages() = with(binding) {
        isVideoTabSelected = false           // Set state to Image
        uploadTV.text = "Upload Image"
        imageRV.visibility = View.VISIBLE
        videoRV.visibility = View.GONE

        imagesTV.setBackgroundResource(R.drawable.tab_selected)
        imagesTV.setTextColor(ContextCompat.getColor(this@PortfolioActivity, R.color.white))

        videosTV.setBackgroundResource(R.drawable.unselected_tab)
        videosTV.setTextColor(ContextCompat.getColor(this@PortfolioActivity, R.color.black))
    }

    private fun showVideos() = with(binding) {
        isVideoTabSelected = true            // Set state to Video
        uploadTV.text = "Upload Video"      // Change button text
        imageRV.visibility = View.GONE
        videoRV.visibility = View.VISIBLE

        videosTV.setBackgroundResource(R.drawable.tab_selected)
        videosTV.setTextColor(ContextCompat.getColor(this@PortfolioActivity, R.color.white))

        imagesTV.setBackgroundResource(R.drawable.unselected_tab)
        imagesTV.setTextColor(ContextCompat.getColor(this@PortfolioActivity, R.color.black))
    }
}
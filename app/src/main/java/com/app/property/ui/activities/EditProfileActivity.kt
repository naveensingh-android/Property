package com.app.property.ui.activities

import android.Manifest
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.app.property.R
import com.app.property.dataModel.SelectSpecialtyModel
import com.app.property.adapter.agentFlowAdapter.SelectSpecialtyAdapter
import com.app.property.databinding.ActivityEditProfileBinding
import com.app.property.databinding.DialogImagePickerBinding
import com.app.property.utils.setSafeOnClickListener
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.io.File

class EditProfileActivity : AppCompatActivity() {

    private val binding: ActivityEditProfileBinding by lazy {
        ActivityEditProfileBinding.inflate(layoutInflater)
    }

    private var tempVideoUri: Uri? = null
    private var selectedVideoUri: Uri? = null

    // 1. Updated Gallery Picker Contract for Video Only
    private val pickVideoMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        uri?.let { handleVideoSelected(it) }
    }

    // 2. Updated Camera Contract for Video Recording
    private val recordVideo = registerForActivityResult(ActivityResultContracts.CaptureVideo()) { success ->
        if (success) {
            tempVideoUri?.let { handleVideoSelected(it) }
        }
    }

    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            openVideoCamera()
        }
    }

    private lateinit var adapter: SelectSpecialtyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecyclerView()
        setUpClicks()
    }

    private fun handleVideoSelected(uri: Uri) {
        selectedVideoUri = uri
        with(binding) {
            // Toggle view visibility structures
            videoPreviewVV.visibility = View.VISIBLE
            removeImageIV.visibility = View.VISIBLE
            playOverlayIV.visibility = View.VISIBLE
            uploadPlaceholderLL.visibility = View.GONE

            // Set up video playback
            videoPreviewVV.setVideoURI(uri)

            // Auto play loop configuration
            videoPreviewVV.setOnPreparedListener { mediaPlayer ->
                mediaPlayer.isLooping = true
                // Mute preview playback if preferred by modifying audio volumes:
                // mediaPlayer.setVolume(0f, 0f)
                videoPreviewVV.start()
            }
        }
    }

    private fun resetVideoSelection() {
        selectedVideoUri = null
        with(binding) {
            // Stop current playback cleanly
            if (videoPreviewVV.isPlaying) {
                videoPreviewVV.stopPlayback()
            }

            // Toggle view visibilities back to default state
            videoPreviewVV.visibility = View.GONE
            removeImageIV.visibility = View.GONE
            playOverlayIV.visibility = View.GONE
            uploadPlaceholderLL.visibility = View.VISIBLE
        }
    }

    private fun setUpClicks() = with(binding) {
        saveTV.setOnClickListener {
            finish()
        }

        backIV.setOnClickListener {
            finish()
        }

        // Click wrapper layer to pick video when empty state exists
        uploadVideoCL.setSafeOnClickListener {
            if (selectedVideoUri == null) {
                showVideoPickerOptions()
            }
        }

        // Cancel / Cross click behavior to clear selected video item
        removeImageIV.setSafeOnClickListener {
            resetVideoSelection()
        }

        // Manual play control helper on preview container interaction
        playOverlayIV.setSafeOnClickListener {
            if (videoPreviewVV.isPlaying) {
                videoPreviewVV.pause()
                // optional asset swap or changing transparency to signal state
            } else {
                videoPreviewVV.start()
            }
        }
    }

    private fun openVideoCamera() {
        val videoFile = File(cacheDir, "camera_video.mp4")
        val uri = FileProvider.getUriForFile(
            this,
            "${applicationContext.packageName}.provider",
            videoFile
        )
        tempVideoUri = uri
        recordVideo.launch(uri)
    }

    private fun showVideoPickerOptions() {
        val bottomSheet = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        val dialogBinding = DialogImagePickerBinding.inflate(LayoutInflater.from(this))
        bottomSheet.setContentView(dialogBinding.root)

        // Modify UI texts dynamically to reflect Video instead of Image if needed
        dialogBinding.cameraLL.setSafeOnClickListener {
            bottomSheet.dismiss()
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        dialogBinding.galleryLL.setSafeOnClickListener {
            bottomSheet.dismiss()
            openVideoGallery()
        }

        bottomSheet.show()
    }

    private fun openVideoGallery() {
        // Enforces video elements rule check inside systems media framework structures
        pickVideoMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.VideoOnly))
    }

    private fun setupRecyclerView() {
        adapter = SelectSpecialtyAdapter { selectedItem -> }

        val flexboxLayoutManager = FlexboxLayoutManager(this).apply {
            flexDirection = FlexDirection.ROW
            flexWrap = FlexWrap.WRAP
            justifyContent = JustifyContent.FLEX_START
        }

        binding.specialtyRV.layoutManager = flexboxLayoutManager
        binding.specialtyRV.adapter = adapter

        val specialties = listOf(
            SelectSpecialtyModel(1, "Sales"),
            SelectSpecialtyModel(2, "Rental"),
            SelectSpecialtyModel(3, "New Development"),
            SelectSpecialtyModel(4, "All")
        )

        adapter.submitList(specialties)
    }

    override fun onPause() {
        super.onPause()
        // Prevents leaking background media resources if the user pushes app to background
        if (binding.videoPreviewVV.isPlaying) {
            binding.videoPreviewVV.pause()
        }
    }

    override fun onResume() {
        super.onResume()
        // Auto-resume playback if media file selection persists
        if (selectedVideoUri != null && !binding.videoPreviewVV.isPlaying) {
            binding.videoPreviewVV.start()
        }
    }
}
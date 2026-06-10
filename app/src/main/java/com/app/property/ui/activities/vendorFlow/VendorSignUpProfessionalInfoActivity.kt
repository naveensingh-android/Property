package com.app.property.ui.activities.vendorFlow

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.LocationAdapter
import com.app.property.databinding.ActivityVendorSignUpProfessionalInfoBinding
import com.app.property.databinding.BottomsheetSelectServiceAreaBinding
import com.app.property.databinding.DialogImagePickerBinding
import com.app.property.ui.activities.basicAuth.LandingScreenActivity
import com.app.property.utils.setSafeOnClickListener
import com.app.property.utils.showBottomSheetDialogFullScreen
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.io.File

class VendorSignUpProfessionalInfoActivity : AppCompatActivity() {

    private val binding: ActivityVendorSignUpProfessionalInfoBinding by lazy {
        ActivityVendorSignUpProfessionalInfoBinding.inflate(layoutInflater)
    }

    private var currentFlow: String? = null

    // --- Image Logic Variables & Launchers ---
    private var tempImageUri: Uri? = null
    private var selectedImageUri: Uri? = null

    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        uri?.let { handleImageSelected(it) }
    }

    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            tempImageUri?.let { handleImageSelected(it) }
        }
    }

    private val requestImagePermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            openCamera()
        }
    }

    // --- Video Logic Variables & Launchers ---
    private var tempVideoUri: Uri? = null
    private var selectedVideoUri: Uri? = null

    private val pickVideoMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        uri?.let { handleVideoSelected(it) }
    }

    private val recordVideo = registerForActivityResult(ActivityResultContracts.CaptureVideo()) { success ->
        if (success) {
            tempVideoUri?.let { handleVideoSelected(it) }
        }
    }

    private val requestVideoPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            openVideoCamera()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        currentFlow = intent.getStringExtra(LandingScreenActivity.EXTRA_FLOW_TYPE)
        setupClicks()
    }

    private fun setupClicks() = with(binding) {
        serviceAreasTV.setSafeOnClickListener {
            openSelectServiceAreaBottomSheet()
        }

        backIV.setOnClickListener {
            finish()
        }

        continueTV.setSafeOnClickListener {
            val intent = Intent(this@VendorSignUpProfessionalInfoActivity, VendorSignUpSubscriptionPlanActivity::class.java)
            intent.putExtra(LandingScreenActivity.EXTRA_FLOW_TYPE, currentFlow)
            startActivity(intent)
        }

        uploadImageCL.setSafeOnClickListener {
            if (selectedImageUri == null) {
                showImagePickerOptions()
            }
        }

        removeImageIV.setSafeOnClickListener {
            resetImageSelection()
        }

        uploadVideoCL.setSafeOnClickListener {
            if (selectedVideoUri == null) {
                showVideoPickerOptions()
            }
        }

        removeVideoIV.setSafeOnClickListener {
            resetVideoSelection()
        }

        playOverlayIV.setSafeOnClickListener {
            if (videoPreviewVV.isPlaying) {
                videoPreviewVV.pause()
            } else {
                videoPreviewVV.start()
            }
        }
    }

    private fun showImagePickerOptions() {
        val bottomSheet = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        val dialogBinding = DialogImagePickerBinding.inflate(LayoutInflater.from(this))
        bottomSheet.setContentView(dialogBinding.root)

        dialogBinding.cameraLL.setSafeOnClickListener {
            bottomSheet.dismiss()
            requestImagePermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        dialogBinding.galleryLL.setSafeOnClickListener {
            bottomSheet.dismiss()
            openGallery()
        }
        bottomSheet.show()
    }

    private fun openGallery() {
        pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
    }

    private fun openCamera() {
        val imageFile = File(cacheDir, "camera_image.jpg")

        // Create a non-nullable local variable
        val providerUri: Uri = FileProvider.getUriForFile(
            this,
            "${applicationContext.packageName}.provider",
            imageFile
        )

        tempImageUri = providerUri

        takePicture.launch(providerUri)
    }

    private fun handleImageSelected(uri: Uri) = with(binding) {
        selectedImageUri = uri
        imagePreviewIV.visibility = View.VISIBLE
        imagePreviewIV.setImageURI(uri)
        removeImageIV.visibility = View.VISIBLE
        uploadPlaceholderLL.visibility = View.GONE
    }

    private fun resetImageSelection() = with(binding) {
        selectedImageUri = null
        imagePreviewIV.setImageURI(null)
        imagePreviewIV.visibility = View.GONE
        removeImageIV.visibility = View.GONE
        uploadPlaceholderLL.visibility = View.VISIBLE
    }

    // --- Video Handling Helpers ---
    private fun showVideoPickerOptions() {
        val bottomSheet = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        val dialogBinding = DialogImagePickerBinding.inflate(LayoutInflater.from(this))
        bottomSheet.setContentView(dialogBinding.root)

        dialogBinding.cameraLL.setSafeOnClickListener {
            bottomSheet.dismiss()
            requestVideoPermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        dialogBinding.galleryLL.setSafeOnClickListener {
            bottomSheet.dismiss()
            openVideoGallery()
        }
        bottomSheet.show()
    }

    private fun openVideoGallery() {
        pickVideoMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.VideoOnly))
    }

    private fun openVideoCamera() {
        val videoFile = File(cacheDir, "camera_video.mp4")

        // Create a non-nullable local variable
        val providerUri: Uri = FileProvider.getUriForFile(
            this,
            "${applicationContext.packageName}.provider",
            videoFile
        )

        tempVideoUri = providerUri

        recordVideo.launch(providerUri)
    }

    private fun handleVideoSelected(uri: Uri) = with(binding) {
        selectedVideoUri = uri
        videoPreviewVV.visibility = View.VISIBLE
        removeVideoIV.visibility = View.VISIBLE
        playOverlayIV.visibility = View.VISIBLE
        uploadPlaceholderVideoLL.visibility = View.GONE

        videoPreviewVV.setVideoURI(uri)
        videoPreviewVV.setOnPreparedListener { mediaPlayer ->
            mediaPlayer.isLooping = true
            videoPreviewVV.start()
        }
    }

    private fun resetVideoSelection() = with(binding) {
        selectedVideoUri = null
        if (videoPreviewVV.isPlaying) {
            videoPreviewVV.stopPlayback()
        }
        videoPreviewVV.visibility = View.GONE
        removeVideoIV.visibility = View.GONE
        playOverlayIV.visibility = View.GONE
        uploadPlaceholderVideoLL.visibility = View.VISIBLE
    }

    // --- Lifecycle Activity Hooks ---
    override fun onPause() {
        super.onPause()
        if (binding.videoPreviewVV.isPlaying) {
            binding.videoPreviewVV.pause()
        }
    }

    override fun onResume() {
        super.onResume()
        if (selectedVideoUri != null && !binding.videoPreviewVV.isPlaying) {
            binding.videoPreviewVV.start()
        }
    }

    // --- Service Area Dialog Loader ---
    private fun openSelectServiceAreaBottomSheet() {
        showBottomSheetDialogFullScreen(
            this,
            BottomsheetSelectServiceAreaBinding::inflate
        ) { sheetBinding, dialog ->
            val locationAdapter = LocationAdapter()
            sheetBinding.locationRV.apply {
                layoutManager = LinearLayoutManager(this@VendorSignUpProfessionalInfoActivity)
                adapter = locationAdapter
            }

            val dummyLocations = listOf(
                "Long Island University Brooklyn Campus",
                "New York University Manhattan",
                "Brooklyn Heights Promenade",
                "Central Park West Area",
                "Statue of Liberty Park",
                "Empire State Building Area"
            )
            locationAdapter.submitList(dummyLocations)

            sheetBinding.backIV.setSafeOnClickListener { dialog.dismiss() }
            sheetBinding.doneTV.text = "Done"
            sheetBinding.doneTV.setSafeOnClickListener {
                val selectedList = locationAdapter.getSelectedItems()
                if (selectedList.isNotEmpty()) {
                    binding.serviceAreasTV.text = selectedList.joinToString(", ")
                } else {
                    binding.serviceAreasTV.text = ""
                    binding.serviceAreasTV.hint = "Select Service Area"
                }
                dialog.dismiss()
            }
        }
    }
}
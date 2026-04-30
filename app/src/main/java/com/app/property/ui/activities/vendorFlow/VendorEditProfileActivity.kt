package com.app.property.ui.activities.vendorFlow

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.app.property.R
import com.app.property.databinding.ActivityVendorEditProfileBinding
import com.app.property.databinding.DialogImagePickerBinding
import com.app.property.utils.setSafeOnClickListener
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.io.File

class VendorEditProfileActivity : AppCompatActivity() {

    private val binding: ActivityVendorEditProfileBinding by lazy {
        ActivityVendorEditProfileBinding.inflate(layoutInflater)
    }

    private var tempImageUri: Uri? = null

    // 1. Gallery Launcher
    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            binding.profileIV.setImageURI(uri)
        }
    }

    // 2. Camera Launcher
    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            tempImageUri?.let { uri ->
                binding.profileIV.setImageURI(uri)
            }
        }
    }

    // 3. Permission Launcher
    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            openCamera()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupClicks()
    }

    private fun setupClicks() = with(binding) {
        backIV.setSafeOnClickListener {
            finish()
        }

        portfolioCV.setSafeOnClickListener {
            startActivity(Intent(this@VendorEditProfileActivity, PortfolioActivity::class.java))
        }

        saveTV.setSafeOnClickListener {
            finish()
        }

        editProfileTV.setSafeOnClickListener {
            showImagePickerOptions()
        }
    }

    private fun showImagePickerOptions() {
        val bottomSheet = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        val dialogBinding = DialogImagePickerBinding.inflate(LayoutInflater.from(this))
        bottomSheet.setContentView(dialogBinding.root)

        dialogBinding.cameraLL.setSafeOnClickListener {
            bottomSheet.dismiss()
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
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
        val imageFile = File(cacheDir, "profile_temp_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(
            this,
            "$packageName.provider",
            imageFile
        )
        tempImageUri = uri
        takePicture.launch(uri)
    }
}
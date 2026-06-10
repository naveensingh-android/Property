package com.app.property.ui.activities.buyerFlow

import android.Manifest
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.AmenityAdapter
import com.app.property.adapter.buyerFlowAdapter.FurnitureOptionsAdapter
import com.app.property.dataModel.FurnitureOption
import com.app.property.databinding.ActivityPostPropertyBinding
import com.app.property.databinding.UploadImageBottomsheetBinding
import com.app.property.utils.setSafeOnClickListener
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.io.File

class PostPropertyActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityPostPropertyBinding.inflate(layoutInflater)
    }

    private val furnitureList = mutableListOf<FurnitureOption>()

    private val furnitureAdapter by lazy {
        FurnitureOptionsAdapter(
            onDeleteClicked = { position -> removeFurnitureItem(position) }
        )
    }


    private var tempImageUri: Uri? = null

    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        uri?.let { handleImageSelected(it) }
    }

    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            tempImageUri?.let { handleImageSelected(it) }
        }
    }

    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            openCamera()
        }
    }
    private val amenityAdapter by lazy {
        AmenityAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupRecycler()
        setupRecyclerView()
        setupClicks()
        addFurnitureItem()
    }

    private fun openCamera() {
        val imageFile = File(cacheDir, "camera_image.jpg")
        val uri = FileProvider.getUriForFile(
            this,
            "${applicationContext.packageName}.provider", // Use dynamic package name
            imageFile
        )
        tempImageUri = uri
        takePicture.launch(uri)
    }


    private fun handleImageSelected(uri: Uri) {
        with(binding) {
            // Show the preview ImageView
            imagePreviewIV.visibility = android.view.View.VISIBLE
            imagePreviewIV.setImageURI(uri)

            // Hide the placeholder icons/text
            uploadPlaceholderLL.visibility = android.view.View.GONE
        }
    }

    private fun setupRecycler() = with(binding) {
        val flexboxLayoutManager = FlexboxLayoutManager(this@PostPropertyActivity).apply {
            flexDirection = FlexDirection.ROW
            justifyContent = JustifyContent.FLEX_START
        }

        amenitiesRV.layoutManager = flexboxLayoutManager
        amenitiesRV.adapter = amenityAdapter

        val amenityList = listOf(
            "Balcony", "Parking", "Furnished", "Built in Wardrobes",
            "Pool", "Private Garden", "Zym Area", "Central AC",
            "Kitchen Appliances", "Barbecue Area", "+ Add More"
        )

        amenityAdapter.submitList(amenityList)
    }

    private fun setupRecyclerView() = with(binding) {
        furnitureOptionsRV.apply {
            layoutManager = LinearLayoutManager(this@PostPropertyActivity)
            adapter = furnitureAdapter
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        addMoreTV.setOnClickListener {
            addFurnitureItem()
        }

        uploadImageCL.setSafeOnClickListener {
            openUploadImageBottomSheet()
        }
    }

    private fun openUploadImageBottomSheet() {
        val bottomSheet = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        val dialogBinding = UploadImageBottomsheetBinding.inflate(LayoutInflater.from(this))
        bottomSheet.setContentView(dialogBinding.root)

        dialogBinding.takePhotoLayout.setSafeOnClickListener {
            bottomSheet.dismiss()
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        dialogBinding.choosePhotoLayout.setSafeOnClickListener {
            bottomSheet.dismiss()
            openGallery()
        }
        dialogBinding.cancelIV.setSafeOnClickListener {
            bottomSheet.dismiss()
        }

        bottomSheet.show()
    }

    private fun openGallery() {
        pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
    }

    private fun addFurnitureItem() {
        furnitureList.add(FurnitureOption())
        furnitureAdapter.submitList(furnitureList.toList())
    }

    private fun removeFurnitureItem(position: Int) {
        if (position in furnitureList.indices) {
            furnitureList.removeAt(position)
            furnitureAdapter.submitList(furnitureList.toList())
        }
    }
}
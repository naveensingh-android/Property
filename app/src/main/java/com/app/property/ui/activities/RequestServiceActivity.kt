package com.app.property.ui.activities

import android.Manifest
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.app.property.R
import com.app.property.databinding.ActivityRequestServiceBinding
import com.app.property.databinding.AlertDialogAddResponseBinding
import com.app.property.databinding.AlertDialogRequestSubmittedBinding
import com.app.property.databinding.DialogImagePickerBinding
import com.app.property.utils.DotDecorator
import com.app.property.utils.SelectionDecorator
import com.app.property.utils.setSafeOnClickListener
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.prolificinteractive.materialcalendarview.CalendarDay
import com.prolificinteractive.materialcalendarview.MaterialCalendarView
import java.io.File

class RequestServiceActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityRequestServiceBinding.inflate(layoutInflater)
    }
    private var tempImageUri: Uri? = null

    // 1. Updated Gallery Launcher
    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        uri?.let { handleImageSelected(it) }
    }

    // 2. Updated Camera Launcher
    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            tempImageUri?.let { handleImageSelected(it) }
        }
    }

    // 3. Permission Launcher
    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            openCamera()
        }
    }

    private var selectedDate: CalendarDay? = null
    private val datesWithDots: MutableSet<CalendarDay> = mutableSetOf<CalendarDay>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
        setupCalendarLogic()
    }
    // Helper function to update UI
    private fun handleImageSelected(uri: Uri) {
        with(binding) {
            // Show the preview ImageView
            imagePreviewIV.visibility = android.view.View.VISIBLE
            imagePreviewIV.setImageURI(uri)

            // Hide the placeholder icons/text
            uploadPlaceholderLL.visibility = android.view.View.GONE
        }
    }


    private fun setupCalendarLogic() = with(binding) {
        calendarView.selectionMode = MaterialCalendarView.SELECTION_MODE_SINGLE

        calendarView.selectionColor = Color.TRANSPARENT

        calendarView.setOnDateChangedListener { _, date, selected ->
            if (selectedDate == date) {
                if (datesWithDots.contains(date)) {
                    datesWithDots.remove(date)
                } else {
                    datesWithDots.add(date)
                }
            }

            selectedDate = date
            refreshDecorators()
        }
    }

    private fun refreshDecorators() {
        binding.calendarView.removeDecorators()

        selectedDate?.let { day ->
            binding.calendarView.addDecorator(
                SelectionDecorator(this@RequestServiceActivity, day)
            )
        }

        for (dotDate: CalendarDay in datesWithDots) {
            val dotColor = ContextCompat.getColor(this@RequestServiceActivity, R.color.white)
            binding.calendarView.addDecorator(
                DotDecorator(dotColor, dotDate)
            )
        }
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        requestServiceTV.setSafeOnClickListener {
            openRequestSubmittedAlertDialog()
        }

        uploadImageCL.setSafeOnClickListener {
            showImagePickerOptions()
        }
    }


    private fun openGallery() {
        pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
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


    private fun openRequestSubmittedAlertDialog() {
        val binding = AlertDialogRequestSubmittedBinding.inflate(LayoutInflater.from(this@RequestServiceActivity))
        val builder = AlertDialog.Builder(this@RequestServiceActivity, R.style.CustomAlertDialogStyle)
        builder.setView(binding.root)
        val dialog = builder.create()
        with(binding) {
            okayTV.setOnClickListener {
                dialog.dismiss()
            }
        }
        dialog.show()
    }

}
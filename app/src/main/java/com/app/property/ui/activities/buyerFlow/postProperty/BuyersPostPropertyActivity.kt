package com.app.property.ui.activities.buyerFlow.postProperty

import android.app.AlertDialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.property.R
import com.app.property.adapter.StatusAdapter
import com.app.property.dataModel.statusModel
import com.app.property.databinding.ActivityBuyersPostPropertyBinding
import com.app.property.databinding.PopupSubmissionSuccessfullBinding
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent

class BuyersPostPropertyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuyersPostPropertyBinding
    private val propertyTypeList = mutableListOf<statusModel>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBuyersPostPropertyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupAmenities()
        setupData()
        setClicks()

    }
    private fun setClicks(){
        binding.apply {
            saveTV.setOnClickListener {
                showSuccessPopup()
            }
        }
    }
    private fun setupData() {
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.condo)))
        propertyTypeList.add(statusModel(getString(R.string.co_op)))
    }
    private fun showSuccessPopup() {
        val dialogBinding = PopupSubmissionSuccessfullBinding.inflate(layoutInflater)

        val builder = AlertDialog.Builder(this)
        builder.setView(dialogBinding.root)

        val dialog = builder.create()
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.show()

        dialogBinding.doneTV.setOnClickListener {
            dialog.dismiss()
        }
    }
    private fun setupAmenities() = with(binding) {
        binding.amenitiesRV.apply {
            layoutManager = createFlexboxManager()
            adapter = StatusAdapter(propertyTypeList)
        }
    }
    private fun createFlexboxManager(): FlexboxLayoutManager {
        return FlexboxLayoutManager(this).apply {
            flexDirection = FlexDirection.ROW
            justifyContent = JustifyContent.FLEX_START
        }
    }
}
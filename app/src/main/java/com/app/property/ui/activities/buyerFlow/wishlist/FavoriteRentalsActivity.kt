package com.app.property.ui.activities.buyerFlow.wishlist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.FavoritesAdapter
import com.app.property.databinding.ActivityFavoriteBinding
import com.app.property.databinding.ActivityFavoriteRentalsBinding
import com.app.property.databinding.BottomDeleteListBinding
import com.app.property.utils.showCustomXmlMenu
import com.google.android.material.bottomsheet.BottomSheetDialog

class FavoriteRentalsActivity : AppCompatActivity() {

    private val binding: ActivityFavoriteRentalsBinding by lazy {
        ActivityFavoriteRentalsBinding.inflate(layoutInflater)
    }

    private val mAdapter by lazy { FavoritesAdapter() }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupUI()
        setupClicks()
    }

    private fun setupUI() = with(binding) {
        favoritesRV.apply {
            layoutManager = LinearLayoutManager(this@FavoriteRentalsActivity)
            adapter = mAdapter
        }

        mAdapter.submitList(listOf(1, 2, 3, 4))
    }
    private fun showDeleteBottomSheet() {
        val bottomSheetDialog = BottomSheetDialog(this, R.style.BottomSheetDialogTheme)
        val binding = BottomDeleteListBinding.inflate(layoutInflater)

        binding.cancelTV.setOnClickListener {
            bottomSheetDialog.dismiss()
        }

        binding.deleteTV.setOnClickListener {
            bottomSheetDialog.dismiss()
        }

        bottomSheetDialog.setContentView(binding.root)
        bottomSheetDialog.show()
    }
    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        menuIV.setOnClickListener { view ->
            view.showCustomXmlMenu(
                onRename = {
                    // TODO: Initialize Intent or trigger custom UI flow for renaming
                },
                onDelete = {
                    showDeleteBottomSheet()
                }
            )
        }

    }
}
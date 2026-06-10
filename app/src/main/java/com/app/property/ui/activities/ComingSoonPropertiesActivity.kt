package com.app.property.ui.activities

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupWindow
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.property.adapter.agentFlowAdapter.ComingSoonPropertiesAdapter
import com.app.property.adapter.agentFlowAdapter.ComingSoonPropertiesViewAllAdapter
import com.app.property.databinding.ActivityComingSoonPropertiesBinding
import com.app.property.databinding.PropertyDialogBinding
import com.app.property.utils.setSafeOnClickListener

class ComingSoonPropertiesActivity : AppCompatActivity() {

    private lateinit var adapter: ComingSoonPropertiesAdapter

    private val binding: ActivityComingSoonPropertiesBinding by lazy {
        ActivityComingSoonPropertiesBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        applyEdgeToEdgeInsets()
        setUpClicks()
        setupRecyclerView()
    }

    private fun applyEdgeToEdgeInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    private fun setUpClicks() = with(binding){
        filterIV.setSafeOnClickListener {view ->
            showStatusPopup(view)
        }
        backIV.setOnClickListener {
            finish()
        }
    }

    private fun showStatusPopup(anchorView: View) {
        val dialogBinding = PropertyDialogBinding.inflate(LayoutInflater.from(this))

        val popupWindow = PopupWindow(
            dialogBinding.root,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            true
        )

        popupWindow.isOutsideTouchable = true
        popupWindow.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        // --- Add this block to dim everything perfectly behind the popup ---
        popupWindow.showAsDropDown(anchorView, -250, 0)

        // Window dimming needs to happen immediately AFTER calling showAsDropDown
        val container = popupWindow.contentView.rootView
        val windowManager = getSystemService(WINDOW_SERVICE) as android.view.WindowManager
        val layoutParams = container.layoutParams as android.view.WindowManager.LayoutParams

        // Add the FLAG_DIM_BEHIND flag and set your desired Figma tint intensity (0.4f is sweet)
        layoutParams.flags = layoutParams.flags or android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND
        layoutParams.dimAmount = 0.4f
        windowManager.updateViewLayout(container, layoutParams)
        // -------------------------------------------------------------------

        dialogBinding.allPropertyLayout.setOnClickListener {
            popupWindow.dismiss()
        }

        dialogBinding.myPropertyLayout.setOnClickListener {
            val intent = Intent(this@ComingSoonPropertiesActivity, ComingSoonPropertiesViewAllActivity::class.java)
            startActivity(intent)
            popupWindow.dismiss()
        }
    }


    private fun setupRecyclerView() {
        adapter = ComingSoonPropertiesAdapter{ position ->

            val intent = Intent(this, ComingSoonPropertyDetailActivity::class.java)

            startActivity(intent)
        }

        binding.comingSoonPropertiesRV.apply {
            layoutManager = LinearLayoutManager(this@ComingSoonPropertiesActivity)
            adapter = this@ComingSoonPropertiesActivity.adapter
            setHasFixedSize(true)
        }

        adapter.submitList(listOf(1, 2, 3, 4 , 5 ,6 ,7 ,8))
    }
}

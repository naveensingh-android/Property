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
import com.app.property.adapter.agentFlowAdapter.ComingSoonPropertiesViewAllAdapter
import com.app.property.databinding.ActivityComingSoonPropertiesViewAllBinding
import com.app.property.databinding.PropertyDialogBinding
import com.app.property.utils.setSafeOnClickListener

class ComingSoonPropertiesViewAllActivity : AppCompatActivity() {

    private val binding: ActivityComingSoonPropertiesViewAllBinding by lazy {
        ActivityComingSoonPropertiesViewAllBinding.inflate(layoutInflater)
    }

    private val mAdapter by lazy { ComingSoonPropertiesViewAllAdapter() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        applyEdgeToEdgeInsets()
        setupUI()
        setUpClicks()
    }

    private fun applyEdgeToEdgeInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // Added padding to prevent overlapping with system navigation buttons
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupUI() = with(binding) {
        comingSoonPropertiesViewAllRV.apply {
            layoutManager = LinearLayoutManager(this@ComingSoonPropertiesViewAllActivity)
            adapter = mAdapter
        }
        mAdapter.submitList(listOf(1, 2, 3, 4))
    }

    private fun setUpClicks() = with(binding){
        backIV.setOnClickListener {
            finish()
        }
        addButtonIV.setSafeOnClickListener {
            val intent = Intent(
                this@ComingSoonPropertiesViewAllActivity,
                AddComingSoonPropertyActivity::class.java
            )
            startActivity(intent)
        }

    }

}
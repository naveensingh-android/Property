package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.app.property.databinding.ActivityAfterClickFeaturesBinding

class AfterClickFeaturesActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityAfterClickFeaturesBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
    }

    private fun setupClicks() =with(binding) {
        backIV.setOnClickListener {
            finish()
        }

        setupCoverageToggle(fireCoverageCL, fireArrowIV, fireDescriptionTV)
        setupCoverageToggle(explosionCoverageCL, explosionArrowIV, explosionDescriptionTV)
        setupCoverageToggle(lightningCoverageCL, lightningArrowIV, lightningDescriptionTV)
        setupCoverageToggle(earthquakeCoverageCL, earthquakeArrowIV, earthquakeDescriptionTV)
    }

    private fun setupCoverageToggle(
        container: View,
        arrow: ImageView,
        description: TextView
    ) {
        arrow.rotation = if (description.isVisible) 180f else 0f

        val toggle = View.OnClickListener {
            val shouldExpand = !description.isVisible
            description.isVisible = shouldExpand
            arrow.animate()
                .rotation(if (shouldExpand) 180f else 0f)
                .setDuration(150L)
                .start()
        }

        container.setOnClickListener(toggle)
        arrow.setOnClickListener(toggle)
    }

}

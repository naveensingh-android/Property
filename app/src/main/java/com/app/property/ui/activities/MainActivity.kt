package com.app.property.ui.activities

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.property.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Enable Edge-to-Edge
        enableEdgeToEdge()
        setContentView(binding.root)

        // 2. Handle System Bar Insets for the Root View
        // This ensures the bottom of your layout respects the navigation bar height
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // Apply padding to the root view so content isn't cut off by the nav bar
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // 3. Optional: Logic for BottomNavigationView (if it exists in your XML)
        // If your login screen doesn't have a BottomNav, you can skip this part.
        /*
        binding.bottomNavigationView?.let { nav ->
            ViewCompat.setOnApplyWindowInsetsListener(nav) { view, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                if (nav.visibility == View.GONE) {
                    view.setPadding(0, 0, 0, systemBars.bottom)
                } else {
                    view.setPadding(0, 0, 0, 0)
                }
                insets
            }
        }
        */
    }
}
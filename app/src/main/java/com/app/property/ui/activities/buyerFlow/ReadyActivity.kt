package com.app.property.ui.activities.buyerFlow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.property.R
import com.app.property.databinding.ActivityChatWithAiactivityBinding
import com.app.property.databinding.ActivityReadyBinding

class ReadyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReadyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReadyBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }
}
package com.app.property.ui.activities.basicAuth

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.app.property.databinding.ActivitySplashBinding
import com.app.property.ui.activities.OnboardingQuestionnaireActivity
import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
import com.app.property.ui.activities.buyerFlow.ReadyActivity
import com.app.property.ui.fragment.buyerFlow.BuyersSearchFragment
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private val binding by lazy { ActivitySplashBinding.inflate(layoutInflater) }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        splashDelay()
    }

    private fun splashDelay() {
        lifecycleScope.launch {
            delay(1500)
            startActivity(Intent(this@SplashActivity, OnboardingQuestionnaireActivity::class.java))
            finish()
        }
    }
}
package com.app.property.ui.activities.buyerFlow

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.app.property.databinding.ActivityReadyBinding
import com.app.property.ui.activities.basicAuth.SignUpBasicinfoActivity
import com.app.property.ui.activities.basicAuth.LandingScreenActivity

class ReadyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReadyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReadyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, SignUpBasicinfoActivity::class.java)

            intent.putExtra(LandingScreenActivity.EXTRA_FLOW_TYPE, LandingScreenActivity.FLOW_BUYER)

            startActivity(intent)
            finish()
        }, 5000)

    }
}
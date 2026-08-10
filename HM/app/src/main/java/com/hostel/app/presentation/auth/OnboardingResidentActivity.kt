package com.hostel.app.presentation.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R

class OnboardingResidentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding_resident)

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            startActivity(Intent(this, OnboardingNotificationsActivity::class.java))
        }
    }
}

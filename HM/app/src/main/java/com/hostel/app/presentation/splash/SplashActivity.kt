package com.hostel.app.presentation.splash

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity
import com.hostel.app.presentation.auth.OnboardingManagementActivity
import com.hostel.app.presentation.auth.LoginActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            val isFirstLaunch = sharedPref.getBoolean("is_first_launch", true)
            val isLoggedIn = sharedPref.getBoolean("is_logged_in", false)

            val intent = when {
                isFirstLaunch -> Intent(this, OnboardingManagementActivity::class.java)
                !isLoggedIn -> Intent(this, LoginActivity::class.java)
                else -> Intent(this, MainActivity::class.java)
            }
            startActivity(intent)
            finish()
        }, 3000)
    }
}

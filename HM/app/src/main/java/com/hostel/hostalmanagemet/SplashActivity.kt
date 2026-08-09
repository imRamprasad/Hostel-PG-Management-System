package com.hostel.hostalmanagemet

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)

        // Delay for 3 seconds then start next activity
        Handler(Looper.getMainLooper()).postDelayed({
            val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
            val isFirstLaunch = sharedPref.getBoolean("is_first_launch", true)
            val isLoggedIn = sharedPref.getBoolean("is_logged_in", false)

            val intent = when {
                isFirstLaunch -> Intent(this, com.hostel.app.ui.onboarding.OnboardingManagementActivity::class.java)
                !isLoggedIn -> Intent(this, com.hostel.app.ui.auth.LoginActivity::class.java)
                else -> Intent(this, MainActivity::class.java)
            }
            startActivity(intent)
            finish()
        }, 3000)
    }
}

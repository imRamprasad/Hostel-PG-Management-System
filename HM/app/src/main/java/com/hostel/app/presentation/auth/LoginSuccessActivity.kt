package com.hostel.app.presentation.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity

class LoginSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_success)

        val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val selectedRole = sharedPref.getString("selected_role", "Resident")

        findViewById<TextView>(R.id.tvDescription).text = "You have successfully logged in to your $selectedRole account."

        findViewById<Button>(R.id.btnDashboard).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        findViewById<TextView>(R.id.btnLogout).setOnClickListener {
            sharedPref.edit().putBoolean("is_logged_in", false).apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}

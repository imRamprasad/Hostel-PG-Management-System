package com.hostel.app.ui.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity

class LoginActivity : AppCompatActivity() {

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val selectedRole = sharedPref.getString("selected_role", "RESIDENT") ?: "RESIDENT"

        // UI Components
        val tvRoleTitle = findViewById<TextView>(R.id.tvRoleTitle)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)
        val tvCreateAccount = findViewById<TextView>(R.id.tvCreateAccount)
        val ivLoginHero = findViewById<ImageView>(R.id.ivLoginHero)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnLanguage = findViewById<View>(R.id.btnLanguage)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnTogglePassword = findViewById<ImageButton>(R.id.btnTogglePassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnGoogle = findViewById<View>(R.id.btnGoogle)
        val btnMobile = findViewById<View>(R.id.btnMobile)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)
        val tvChangeRole = findViewById<TextView>(R.id.tvChangeRole)

        // Set UI based on role
        tvRoleTitle.text = when(selectedRole) {
            "OWNER" -> "Owner Login"
            "WARDEN" -> "Warden Login"
            "RESIDENT" -> "Resident Login"
            "SECURITY" -> "Security Login"
            else -> "User Login"
        }
        
        when(selectedRole) {
            "OWNER" -> {
                tvSubtitle.text = getString(R.string.owner_login_subtitle)
                tvCreateAccount.text = getString(R.string.create_owner_account)
                ivLoginHero.setImageResource(R.drawable.owner_login_hero)
            }
            "WARDEN" -> {
                tvSubtitle.text = "Welcome back! Login to manage hostel residents and daily activities."
                tvCreateAccount.text = "Don't have an account? Contact Admin"
                ivLoginHero.setImageResource(R.drawable.hero_management)
            }
            "RESIDENT" -> {
                tvSubtitle.text = "Welcome back! Login to access your room and payments dashboard."
                tvCreateAccount.text = "Don't have an account? Register Now"
                ivLoginHero.setImageResource(R.drawable.hero_resident)
            }
            "SECURITY" -> {
                tvSubtitle.text = "Welcome back! Login to manage hostel entry and security logs."
                tvCreateAccount.text = "Don't have an account? Contact Manager"
                ivLoginHero.setImageResource(R.drawable.hero_notifications)
            }
        }

        // Logic
        btnBack.setOnClickListener {
            startActivity(Intent(this, com.hostel.app.ui.role.RoleSelectionActivity::class.java))
            finish()
        }

        btnTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                btnTogglePassword.setImageResource(R.drawable.ic_eye) // Replace with ic_eye_off if available
            } else {
                etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                btnTogglePassword.setImageResource(R.drawable.ic_eye)
            }
            etPassword.setSelection(etPassword.text.length)
        }

        btnLogin.setOnClickListener {
            // Simulate successful login
            sharedPref.edit().putBoolean("is_logged_in", true).apply()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        tvChangeRole.setOnClickListener {
            startActivity(Intent(this, com.hostel.app.ui.role.RoleSelectionActivity::class.java))
            finish()
        }

        // Feature placeholders
        btnGoogle.setOnClickListener { /* Google Auth */ }
        btnMobile.setOnClickListener { /* Mobile Auth */ }
        btnLanguage.setOnClickListener { /* Language Dialog */ }
        tvForgotPassword.setOnClickListener { /* Forgot Pwd */ }
        tvCreateAccount.setOnClickListener { /* Registration */ }
    }
}

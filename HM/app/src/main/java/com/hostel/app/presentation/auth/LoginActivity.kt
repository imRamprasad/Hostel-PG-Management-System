package com.hostel.app.presentation.auth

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

        val tvRoleTitle = findViewById<TextView>(R.id.tvRoleTitle)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)
        val tvCreateAccount = findViewById<TextView>(R.id.tvCreateAccount)
        val ivLoginHero = findViewById<ImageView>(R.id.ivLoginHero)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnTogglePassword = findViewById<ImageButton>(R.id.btnTogglePassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        tvRoleTitle.text = "$selectedRole Login"

        if (selectedRole == "OWNER") {
            btnRegister.visibility = View.VISIBLE
            tvCreateAccount.visibility = View.GONE
        } else {
            btnRegister.visibility = View.GONE
            tvCreateAccount.visibility = View.VISIBLE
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

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            startActivity(Intent(this, RoleSelectionActivity::class.java))
            finish()
        }

        btnTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            etPassword.inputType = if (isPasswordVisible) 
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD 
            else 
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            etPassword.setSelection(etPassword.text.length)
        }

        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            sharedPref.edit().putBoolean("is_logged_in", true).apply()
            startActivity(Intent(this, LoginSuccessActivity::class.java))
            finish()
        }

        findViewById<View>(R.id.btnMobile).setOnClickListener {
            startActivity(Intent(this, MobileLoginActivity::class.java))
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, OwnerRegistrationActivity::class.java))
        }

        tvCreateAccount.setOnClickListener {
            if (selectedRole == "OWNER") {
                startActivity(Intent(this, OwnerRegistrationActivity::class.java))
            }
        }

        findViewById<TextView>(R.id.tvChangeRole).setOnClickListener {
            startActivity(Intent(this, RoleSelectionActivity::class.java))
            finish()
        }
    }
}

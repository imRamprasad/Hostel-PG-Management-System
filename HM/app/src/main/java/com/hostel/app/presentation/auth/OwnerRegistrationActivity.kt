package com.hostel.app.presentation.auth

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R

class OwnerRegistrationActivity : AppCompatActivity() {

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_owner_registration)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<ImageButton>(R.id.btnPasswordVisibility).setOnClickListener {
            toggleVisibility(findViewById(R.id.etPassword), it as ImageButton)
        }

        findViewById<ImageButton>(R.id.btnConfirmVisibility).setOnClickListener {
            toggleVisibility(findViewById(R.id.etConfirmPassword), it as ImageButton)
        }

        findViewById<Button>(R.id.btnSendOtp).setOnClickListener {
            val intent = Intent(this, OtpVerificationActivity::class.java)
            intent.putExtra("flow", "registration")
            startActivity(intent)
        }
    }

    private fun toggleVisibility(et: EditText, btn: ImageButton) {
        isPasswordVisible = !isPasswordVisible
        et.inputType = if (isPasswordVisible) 
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD 
        else 
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        et.setSelection(et.text.length)
    }
}

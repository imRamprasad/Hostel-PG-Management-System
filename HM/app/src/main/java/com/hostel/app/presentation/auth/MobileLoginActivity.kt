package com.hostel.app.presentation.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R

class MobileLoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mobile_login)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnSendOtp).setOnClickListener {
            val mobile = findViewById<EditText>(R.id.etMobileNumber).text.toString()
            if (mobile.length == 10) {
                val intent = Intent(this, OtpVerificationActivity::class.java)
                intent.putExtra("flow", "login")
                startActivity(intent)
            }
        }
    }
}

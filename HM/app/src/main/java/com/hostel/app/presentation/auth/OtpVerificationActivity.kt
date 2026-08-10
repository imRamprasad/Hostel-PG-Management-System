package com.hostel.app.presentation.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.app.presentation.property.PropertyLocationActivity

class OtpVerificationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp_verification)

        val ets = listOf<EditText>(
            findViewById(R.id.etOtp1),
            findViewById(R.id.etOtp2),
            findViewById(R.id.etOtp3),
            findViewById(R.id.etOtp4)
        )

        ets.forEachIndexed { i, et ->
            et.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s?.length == 1 && i < ets.size - 1) ets[i + 1].requestFocus()
                }
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 0 && i > 0) ets[i - 1].requestFocus()
                }
            })
        }

        findViewById<Button>(R.id.btnVerify).setOnClickListener {
            val flow = intent.getStringExtra("flow")
            val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            sharedPref.edit().putBoolean("is_logged_in", true).apply()

            if (flow == "registration") {
                startActivity(Intent(this, PropertyLocationActivity::class.java))
            } else {
                startActivity(Intent(this, LoginSuccessActivity::class.java))
            }
            finish()
        }
    }
}

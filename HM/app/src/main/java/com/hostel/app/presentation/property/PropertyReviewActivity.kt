package com.hostel.app.presentation.property

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity

class PropertyReviewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_property_review)

        val btnBackHeader = findViewById<ImageButton>(R.id.btnBackHeader)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitRegistration)
        val btnBottomBack = findViewById<TextView>(R.id.btnBottomBack)

        btnBackHeader.setOnClickListener {
            finish()
        }

        btnBottomBack.setOnClickListener {
            finish()
        }

        btnSubmit.setOnClickListener {
            // Registration complete! Go to Registration Success Activity
            val intent = Intent(this, com.hostel.app.presentation.auth.RegistrationSuccessActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Logic for individual Edit buttons can be added here
        findViewById<TextView>(R.id.tvEditLoc).setOnClickListener { /* Navigate back to Location */ }
        findViewById<TextView>(R.id.tvEditDetails).setOnClickListener { /* Navigate back to Address/Details */ }
        findViewById<TextView>(R.id.tvEditDocs).setOnClickListener { /* Navigate back to Documents */ }
        findViewById<TextView>(R.id.tvEditOwner).setOnClickListener { /* Navigate back to Registration */ }
    }
}

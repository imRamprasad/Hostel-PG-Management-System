package com.hostel.app.presentation.property

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity

class PropertyAddressActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_property_address)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnNext = findViewById<Button>(R.id.btnNext)
        
        val etPropertyName = findViewById<EditText>(R.id.etPropertyName)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etPincode = findViewById<EditText>(R.id.etPincode)
        val etCity = findViewById<EditText>(R.id.etCity)

        btnBack.setOnClickListener {
            finish()
        }

        btnNext.setOnClickListener {
            // Validate fields
            if (validateInputs(etPropertyName, etAddress, etPincode, etCity)) {
                // Save address and proceed to next step (Documents)
                val intent = Intent(this, PropertyDocumentsActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun validateInputs(vararg editTexts: EditText): Boolean {
        var isValid = true
        for (et in editTexts) {
            if (et.text.toString().trim().isEmpty()) {
                et.error = "This field is required"
                isValid = false
            }
        }
        return isValid
    }
}

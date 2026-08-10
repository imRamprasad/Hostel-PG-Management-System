package com.hostel.app.presentation.property

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class PropertyLocationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_property_location)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val fabLocation = findViewById<FloatingActionButton>(R.id.fabLocation)

        btnBack.setOnClickListener {
            finish()
        }

        fabLocation.setOnClickListener {
            // Logic to get current GPS location and move map
        }

        btnNext.setOnClickListener {
            // Save location and proceed to property details step
            val intent = Intent(this, PropertyAddressActivity::class.java)
            startActivity(intent)
        }
    }
}

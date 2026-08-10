package com.hostel.app.presentation.property

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity

class PropertyDocumentsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_property_documents)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnNext = findViewById<Button>(R.id.btnNext)

        setupDocCards()

        btnBack.setOnClickListener {
            finish()
        }

        btnNext.setOnClickListener {
            // For now, proceed to Final Success / Dashboard
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun setupDocCards() {
        // Identity Proof
        val identityCard = findViewById<View>(R.id.cardIdentity)
        identityCard.findViewById<TextView>(R.id.tvDocName).text = "Identity Proof *"
        identityCard.findViewById<TextView>(R.id.tvDocDesc).text = "Aadhaar Card / PAN Card / Voter ID"
        identityCard.findViewById<ImageView>(R.id.ivDocIcon).setImageResource(R.drawable.ic_identity)

        // Address Proof
        val addressCard = findViewById<View>(R.id.cardAddress)
        addressCard.findViewById<TextView>(R.id.tvDocName).text = "Address Proof *"
        addressCard.findViewById<TextView>(R.id.tvDocDesc).text = "Utility Bill / Rent Agreement / Bank Statement"
        addressCard.findViewById<ImageView>(R.id.ivDocIcon).setImageResource(R.drawable.ic_home_location)

        // Property Proof
        val propertyCard = findViewById<View>(R.id.cardProperty)
        propertyCard.findViewById<TextView>(R.id.tvDocName).text = "Property Proof *"
        propertyCard.findViewById<TextView>(R.id.tvDocDesc).text = "Ownership Document / Agreement / Registry"
        propertyCard.findViewById<ImageView>(R.id.ivDocIcon).setImageResource(R.drawable.ic_property_doc)

        // Business License
        val businessCard = findViewById<View>(R.id.cardBusiness)
        businessCard.findViewById<TextView>(R.id.tvDocName).text = "Business / Trade License (Optional)"
        businessCard.findViewById<TextView>(R.id.tvDocDesc).text = "If applicable"
        businessCard.findViewById<ImageView>(R.id.ivDocIcon).setImageResource(R.drawable.ic_business_license)
    }
}

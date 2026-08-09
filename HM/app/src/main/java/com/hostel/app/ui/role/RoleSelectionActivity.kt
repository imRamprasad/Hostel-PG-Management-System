package com.hostel.app.ui.role

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.hostel.hostalmanagemet.R
import com.hostel.hostalmanagemet.MainActivity

class RoleSelectionActivity : AppCompatActivity() {

    private var selectedRole: String? = null
    private lateinit var cards: List<CardView>
    private lateinit var roleKeys: List<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role_selection)

        val cardOwner = findViewById<CardView>(R.id.cardOwner)
        val cardWarden = findViewById<CardView>(R.id.cardWarden)
        val cardResident = findViewById<CardView>(R.id.cardResident)
        val cardSecurity = findViewById<CardView>(R.id.cardSecurity)
        
        cards = listOf(cardOwner, cardWarden, cardResident, cardSecurity)
        roleKeys = listOf("OWNER", "WARDEN", "RESIDENT", "SECURITY")

        val btnContinue = findViewById<Button>(R.id.btnContinue)

        cards.forEachIndexed { index, card ->
            card.setOnClickListener {
                selectRole(roleKeys[index])
            }
        }

        btnContinue.setOnClickListener {
            if (selectedRole != null) {
                saveRoleAndContinue()
            }
        }
        
        // Initial state: nothing selected (or Owner if you prefer)
        updateUi()
    }

    private fun selectRole(role: String) {
        selectedRole = role
        updateUi()
    }

    private fun updateUi() {
        cards.forEachIndexed { index, card ->
            val isSelected = roleKeys[index] == selectedRole
            val layout = card.getChildAt(0) as? LinearLayout
            
            if (isSelected) {
                layout?.setBackgroundResource(R.drawable.card_owner_selected)
                // If there's a checkmark FrameLayout, we could show it here.
                // Currently only Owner has it in XML.
            } else {
                layout?.setBackgroundResource(R.drawable.card_default)
            }
        }
    }

    private fun saveRoleAndContinue() {
        val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("selected_role", selectedRole)
            putBoolean("is_first_launch", false)
            apply()
        }

        // Navigate to LoginActivity after role selection
        val intent = Intent(this, com.hostel.app.ui.auth.LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}

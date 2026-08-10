package com.hostel.app.presentation.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.hostel.hostalmanagemet.R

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

        cards.forEachIndexed { index, card ->
            card.setOnClickListener {
                selectedRole = roleKeys[index]
                updateUi()
            }
        }

        findViewById<Button>(R.id.btnContinue).setOnClickListener {
            if (selectedRole != null) {
                saveRoleAndContinue()
            }
        }
        
        updateUi()
    }

    private fun updateUi() {
        cards.forEachIndexed { index, card ->
            val isSelected = roleKeys[index] == selectedRole
            val layout = card.getChildAt(0) as? LinearLayout
            layout?.setBackgroundResource(if (isSelected) R.drawable.card_owner_selected else R.drawable.card_default)
        }
    }

    private fun saveRoleAndContinue() {
        val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        sharedPref.edit().putString("selected_role", selectedRole).putBoolean("is_first_launch", false).apply()

        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}

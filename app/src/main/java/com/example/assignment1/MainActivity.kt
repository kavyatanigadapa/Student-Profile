package com.example.assignment1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var showBtn: Button
    private lateinit var profileContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        showBtn = findViewById(R.id.showBtn)
        profileContainer = findViewById(R.id.profileContainer)

        // Button click listener
        showBtn.setOnClickListener {
            // Make the student profile visible
            profileContainer.visibility = View.VISIBLE
            
            // Disable button after showing profile
            showBtn.isEnabled = false
            showBtn.text = getString(R.string.profile_title)

            // Display Toast message
            Toast.makeText(
                this@MainActivity,
                "Student Profile Displayed",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}

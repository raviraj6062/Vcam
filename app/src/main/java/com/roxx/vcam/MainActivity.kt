package com.roxx.vcam

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val activationLayout = findViewById<LinearLayout>(R.id.activation_layout)
        val vcamLayout = findViewById<LinearLayout>(R.id.vcam_layout)
        val etKey = findViewById<EditText>(R.id.et_key)
        val btnActivate = findViewById<Button>(R.id.btn_activate)
        
        if (LicenseManager.isPremium(this)) {
            activationLayout.visibility = LinearLayout.GONE
            vcamLayout.visibility = LinearLayout.VISIBLE
        }

        btnActivate.setOnClickListener {
            val key = etKey.text.toString()
            if (LicenseManager.activateKey(this, key)) {
                Toast.makeText(this, "Activated!", Toast.LENGTH_SHORT).show()
                activationLayout.visibility = LinearLayout.GONE
                vcamLayout.visibility = LinearLayout.VISIBLE
            } else {
                Toast.makeText(this, "Invalid Key", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btn_select_video).setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply { type = "video/*" }
            startActivityForResult(intent, 100)
        }
    }
}

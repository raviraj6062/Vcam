package com.roxx.vcam

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 50, 50, 50)
        }
        
        val title = TextView(this).apply {
            text = "ROXX VCam"
            textSize = 24f
        }
        layout.addView(title)
        
        val etKey = EditText(this).apply {
            hint = "Enter Activation Key"
        }
        layout.addView(etKey)
        
        val btnActivate = Button(this).apply {
            text = "Activate"
        }
        layout.addView(btnActivate)

        btnActivate.setOnClickListener {
            val key = etKey.text.toString()
            if (LicenseManager.activateKey(this, key)) {
                Toast.makeText(this, "Activated!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Invalid Key", Toast.LENGTH_SHORT).show()
            }
        }

        setContentView(layout)
    }
}

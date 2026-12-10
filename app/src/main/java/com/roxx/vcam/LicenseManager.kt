package com.roxx.vcam

import android.content.Context
import android.provider.Settings
import java.security.MessageDigest

object LicenseManager {
    private const val SECRET = "ROXX_VCAM_SECRET_2026"
    
    fun isPremium(context: Context): Boolean {
        val prefs = context.getSharedPreferences("vcam_prefs", Context.MODE_PRIVATE)
        return prefs.getBoolean("is_premium", false)
    }

    fun activateKey(context: Context, key: String): Boolean {
        val androidId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        val expectedKey = generateKey(androidId)
        return if (key.trim().uppercase() == expectedKey) {
            context.getSharedPreferences("vcam_prefs", Context.MODE_PRIVATE).edit().putBoolean("is_premium", true).apply()
            true
        } else {
            false
        }
    }

    private fun generateKey(androidId: String): String {
        val md = MessageDigest.getInstance("SHA-256")
        val hash = md.digest((androidId + SECRET).toByteArray())
        return hash.take(8).joinToString("") { "%02x".format(it) }.uppercase()
    }
}

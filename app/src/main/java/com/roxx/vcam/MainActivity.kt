package com.roxx.vcam

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import com.roxx.vcam.ui.theme.ROXXTheme

class MainActivity : AppCompatActivity() {
    private var videoUri by mutableStateOf<Uri?>(null)
    private var keyInput by mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ComposeView(this).apply {
            setContent {
                ROXXTheme {
                    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                        MainScreen()
                    }
                }
            }
        })
    }

    @Composable
    fun MainScreen() {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("ROXX VCam", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(32.dp))

            if (!LicenseManager.isPremium(this@MainActivity)) {
                OutlinedTextField(
                    value = keyInput,
                    onValueChange = { keyInput = it },
                    label = { Text("Enter Activation Key") }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    if (LicenseManager.activateKey(this@MainActivity, keyInput)) {
                        Toast.makeText(this@MainActivity, "Activated!", Toast.LENGTH_SHORT).show()
                        recreate()
                    } else {
                        Toast.makeText(this@MainActivity, "Invalid Key", Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Text("Activate")
                }
            } else {
                Button(onClick = {
                    val intent = Intent(Intent.ACTION_GET_CONTENT).apply { type = "video/*" }
                    startActivityForResult(intent, 100)
                }) {
                    Text("Select Video")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Switch(checked = false, onCheckedChange = { /* Toggle VCam state */ })
                Text("Toggle Virtual Camera")
            }
        }
    }
}

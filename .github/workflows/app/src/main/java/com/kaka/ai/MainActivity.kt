package com.kaka.ai

import android.Manifest
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                KakaScreen()
            }
        }
    }
}

@Composable
fun KakaScreen() {
    var expression by remember { mutableStateOf("Neutral") }
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results[Manifest.permission.RECORD_AUDIO] == true) {
            context.startForegroundService(Intent(context, VoiceService::class.java))
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("KAKA AI", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        // Placeholder avatar: a 2D stand-in, not the planned 3D model.
        Canvas(modifier = Modifier.size(200.dp)) {
            drawCircle(color = Color(0xFF1E5AA8), radius = size.minDimension / 2.2f)
            drawCircle(
                color = Color(0xFFC0C0C0),
                radius = size.minDimension / 6f,
                center = Offset(size.width / 2, size.height / 2)
            )
        }

        Spacer(Modifier.height(12.dp))
        Text("Expression: $expression")
        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Happy", "Sad", "Curious", "Neutral").forEach { label ->
                OutlinedButton(onClick = { expression = label }) { Text(label) }
            }
        }

        Spacer(Modifier.height(24.dp))
        Button(onClick = {
            permissionLauncher.launch(
                arrayOf(Manifest.permission.RECORD_AUDIO, Manifest.permission.POST_NOTIFICATIONS)
            )
        }) {
            Text("Start listening (service notification shown)")
        }

        Spacer(Modifier.height(8.dp))
        Text(
            "Wake word 'Hey Kaka' is not implemented yet. Phase 1 only shows the service.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

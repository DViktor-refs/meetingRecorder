package com.example.meetingassistant.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.meetingassistant.ui.screens.composables.MicrophoneIcon

import androidx.core.content.ContextCompat
import java.io.File
import androidx.compose.runtime.DisposableEffect
import com.example.meetingassistant.AudioRecorder
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

@Composable
fun StartMeetingScreen(onStart: () -> Unit) {
    val context = LocalContext.current
    val appContext = context.applicationContext
    val outputFile = remember { File(context.cacheDir, "meeting_recording.mp4") }

    var isRecording by remember { mutableStateOf(false) }
    var audioRecorder by remember { mutableStateOf<AudioRecorder?>(null) }
    var elapsedTime by remember { mutableStateOf(0) } // másodpercben

    // permission launcher
    val requestPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            try {
                audioRecorder = AudioRecorder(appContext, outputFile).also { it.startRecording() }
                isRecording = true
                elapsedTime = 0
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    // ha recording közben vagyunk → indítjuk az időzítőt
    LaunchedEffect(isRecording) {
        if (isRecording) {
            while (isActive) {
                delay(1000L)
                elapsedTime += 1
            }
        }
    }

    DisposableEffect(key1 = audioRecorder) {
        onDispose {
            audioRecorder?.stopRecording()
            audioRecorder = null
            isRecording = false
            elapsedTime = 0
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(MicrophoneIcon().microphoneIcon, contentDescription = null, modifier = Modifier.size(80.dp))
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (!isRecording) {
                val hasPermission = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.RECORD_AUDIO
                ) == PackageManager.PERMISSION_GRANTED

                if (!hasPermission) {
                    requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                } else {
                    try {
                        audioRecorder = AudioRecorder(appContext, outputFile).also { it.startRecording() }
                        isRecording = true
                        elapsedTime = 0
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            } else {
                audioRecorder?.stopRecording()
                audioRecorder = null
                isRecording = false
                onStart()
            }
        }) {
            Text(if (isRecording) "Stop Recording" else "Start Recording")
        }

        // csak akkor mutatjuk, ha ténylegesen rögzítünk
        if (isRecording) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = formatElapsedTime(elapsedTime),
                style = androidx.compose.material3.MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("Record → Summarize → Act")
    }
}

// segédfüggvény: másodpercet átalakítjuk HH:mm:ss formátumba
fun formatElapsedTime(seconds: Int): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return String.format("%02dh : %02dm : %02ds", h, m, s)
}

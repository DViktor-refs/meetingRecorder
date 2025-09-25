package com.example.meetingassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.meetingassistant.ui.screens.ProcessingScreen
import com.example.meetingassistant.ui.screens.RecordingScreen
import com.example.meetingassistant.ui.screens.SearchScreen
import com.example.meetingassistant.ui.screens.StartMeetingScreen
import com.example.meetingassistant.ui.screens.SummaryScreen
import com.example.meetingassistant.ui.theme.MeetingAssistantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeetingAssistantTheme {
                MeetingApp()
            }
        }
    }
}

@Composable
fun MeetingApp() {
    val navController = rememberNavController()
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == "home",
                    onClick = { navController.navigate("home") },
                    label = { Text("Home") },
                    icon = {}
                )
                NavigationBarItem(
                    selected = currentRoute == "meetings",
                    onClick = { navController.navigate("meetings") },
                    label = { Text("Meetings") },
                    icon = {}
                )
                NavigationBarItem(
                    selected = currentRoute == "settings",
                    onClick = { navController.navigate("settings") },
                    label = { Text("Settings") },
                    icon = {}
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                StartMeetingScreen(onStart = { navController.navigate("recording") })
            }
            composable("meetings") {
                SearchScreen()
            }
            composable("settings") {
                SummaryScreen(onShare = {})
            }
            composable("recording") {
                RecordingScreen(onFinish = { navController.navigate("processing") })
            }
            composable("processing") {
                ProcessingScreen()
            }
            composable("summary") {
                SummaryScreen(onShare = {})
            }
        }
    }
}
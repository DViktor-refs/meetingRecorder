package com.example.meetingassistant.ui.screens.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun PreviousMeetingsScreen(meetings: List<String> = listOf("Meeting with ACME", "Product kickoff", "Weekly sync")) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(value = "", onValueChange = {}, placeholder = { Text("Search notes") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(meetings) { meeting ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(meeting, fontWeight = FontWeight.Bold)
                        Text("Short summary preview...", fontSize = 14.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}

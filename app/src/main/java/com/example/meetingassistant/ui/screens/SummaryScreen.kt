package com.example.meetingassistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun SummaryScreen(onShare: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        item {
            Text("Meeting Summary", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Text("AI generated summary of the meeting...", modifier = Modifier.padding(16.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
        item {
            Text("Topics", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(onClick = {}, label = { Text("Budget") })
                AssistChip(onClick = {}, label = { Text("Timeline") })
                AssistChip(onClick = {}, label = { Text("Next Steps") })
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
        item {
            Text("Action Items", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = false, onCheckedChange = {})
                    Text("Send follow-up email")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = false, onCheckedChange = {})
                    Text("Prepare budget draft")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onShare) { Text("Share PDF") }
        }
    }
}
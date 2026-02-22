package com.uddit.clawassistant.ui.reminders

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun RemindersScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "⏰ Reminders & Alarms",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Text("Active Reminders", style = MaterialTheme.typography.titleMedium)
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("📧 Qualcomm Application", fontWeight = FontWeight.Bold)
                    Text("Send CV to amudiraj@qti.qualcomm.com", style = MaterialTheme.typography.bodySmall)
                    Text("Every 30 min", color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("🎯 Interview Prep Platforms", fontWeight = FontWeight.Bold)
                    Text("Check interviews.chat, finalroundai.com", style = MaterialTheme.typography.bodySmall)
                    Text("7:00 AM IST", color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        item {
            Text("Alarms", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 8.dp))
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("🌅 Morning Routine", fontWeight = FontWeight.Bold)
                    Text("Daily at 7:00 AM IST", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

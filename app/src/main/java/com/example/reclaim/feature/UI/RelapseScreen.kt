
package com.example.reclaim.ui.relapse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun RelapseScreen(
    viewModel: RelapseViewModel
) {

    val tracker by viewModel.tracker.collectAsState()
    val relapses by viewModel.relapses.collectAsState()

    var trigger by remember { mutableStateOf("") }
    var mood by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    val currentStreak = viewModel.calculateCurrentStreak()

    LaunchedEffect(Unit) {
        viewModel.startTracking()
    }

    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Abstinence Tracker",
                style = MaterialTheme.typography.headlineMedium
            )

            Card {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Current Streak")

                    Text(
                        text = "$currentStreak Days",
                        style = MaterialTheme.typography.headlineLarge
                    )

                    Text("Longest Streak")

                    Text(
                        text = "${tracker?.longestStreak ?: 0} Days",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Text("Total Relapses: ${relapses.size}")
                }
            }

            Text(
                text = "Record Relapse",
                style = MaterialTheme.typography.titleLarge
            )

            OutlinedTextField(
                value = trigger,
                onValueChange = { trigger = it },
                label = { Text("Trigger") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = mood,
                onValueChange = { mood = it },
                label = { Text("Mood") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("Note (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Button(
                onClick = {
                    viewModel.recordRelapse(
                        trigger = trigger,
                        mood = mood,
                        note = note.ifBlank { null }
                    )

                    // Kosongkan form setelah disimpan
                    trigger = ""
                    mood = ""
                    note = ""
                },
                enabled = trigger.isNotBlank() && mood.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Relapse")
            }

            Text(
                text = "Relapse History",
                style = MaterialTheme.typography.titleLarge
            )

            if (relapses.isEmpty()) {
                Text("No relapse records yet.")
            } else {
                relapses.forEach { relapse ->
                    Card {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("Trigger: ${relapse.trigger}")
                            Text("Mood: ${relapse.mood}")
                            Text("Time: ${formatRelapseData(relapse.occurredAt)}")
                        }
                    }
                }
            }
        }
    }
}

private fun formatRelapseData(timestamp: Long): String{
    val formatter = SimpleDateFormat(
        "dd MMM yyy, HH:mm",
        Locale.getDefault()
    )

    return  formatter.format(Date(timestamp))
}


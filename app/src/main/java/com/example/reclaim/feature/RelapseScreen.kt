
package com.example.reclaim.ui.relapse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RelapseScreen(
    viewModel: RelapseViewModel
) {
    val tracker by viewModel.tracker.collectAsState()
    val relapses by viewModel.relapses.collectAsState()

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
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Longest Streak")

                    Text(
                        text = "${tracker?.longestStreak ?: 0} days",
                        style = MaterialTheme.typography.headlineLarge
                    )

                    Text(
                        text = "Total Relapses: ${relapses.size}"
                    )
                }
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
                            Text("Time: ${relapse.occurredAt}")
                        }
                    }
                }
            }
        }
    }
}
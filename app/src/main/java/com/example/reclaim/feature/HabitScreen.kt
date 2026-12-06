
package com.example.reclaim.feature.habits

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kafabih.reclaim.core.ui.theme.ReclaimTheme

private data class HabitUi(
    val title: String,
    val description: String,
    val isCompleted: Boolean = false
)

@Composable
fun HabitScreen() {
    val habits = remember {
        mutableStateListOf(
            HabitUi(
                title = "Morning Routine",
                description = "Start your day with intention"
            ),
            HabitUi(
                title = "Exercise",
                description = "Move your body for 20 minutes"
            ),
            HabitUi(
                title = "Read",
                description = "Read for at least 15 minutes"
            ),
            HabitUi(
                title = "Drink Water",
                description = "Stay hydrated throughout the day"
            ),
            HabitUi(
                title = "Sleep on Time",
                description = "Prepare for a restful night"
            )
        )
    }

    var showAddHabitDialog by remember { mutableStateOf(false) }
    var newHabitTitle by remember { mutableStateOf("") }
    var newHabitDescription by remember { mutableStateOf("") }
    var showEditHabitDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    var selectedHabitIndex by remember { mutableStateOf(-1) }

    var editHabitTitle by remember { mutableStateOf("") }
    var editHabitDescription by remember { mutableStateOf("") }

    val completedCount = habits.count { it.isCompleted }
    val progress = if(habits.isEmpty()){
        0f
    }else{
        completedCount.toFloat()/habits.size
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    newHabitTitle = ""
                    newHabitDescription = ""
                    showAddHabitDialog = true
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Habit"
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // Daily Progress
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "TODAY'S PROGRESS",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = "$completedCount / ${habits.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    Text(
                        text = when {
                            habits.isEmpty() -> "No habits yet. Add your first habit."
                            completedCount == habits.size -> "All habits completed. Well done!"
                            else -> "${habits.size - completedCount} habits remaining"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Habit List
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "YOUR HABITS",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if (habits.isEmpty()) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "No Habits Yet",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Text(
                                text = "Start building better routines by adding your first habit.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    habits.forEachIndexed { index, habit ->
                        var expanded by remember { mutableStateOf(false) }
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(
                                        horizontal = 16.dp,
                                        vertical = 12.dp
                                    ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = habit.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (habit.isCompleted) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        }
                                    )

                                    Text(
                                        text = habit.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }



                                Box {
                                    IconButton(
                                        onClick = {
                                            expanded = true
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.MoreVert,
                                            contentDescription = "Habit options",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = expanded,
                                        onDismissRequest = {
                                            expanded = false
                                        }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Edit") },
                                            onClick = {
                                                selectedHabitIndex = index
                                                    editHabitTitle = habit.title
                                                editHabitDescription = habit.description
                                                showEditHabitDialog = true
                                                expanded = false
                                            }
                                        )

                                        DropdownMenuItem(
                                            text = { Text("Delete") },
                                            onClick = {
                                                selectedHabitIndex = index
                                                showDeleteDialog = true
                                                expanded = false
                                            }
                                        )
                                    }
                                }

                                Checkbox(
                                    checked = habit.isCompleted,
                                    onCheckedChange = { checked ->
                                        habits[index] = habit.copy(
                                            isCompleted = checked
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Add Habit Dialog
        if (showAddHabitDialog) {
            AlertDialog(
                onDismissRequest = {
                    showAddHabitDialog = false
                },
                title = {
                    Text("Create New Habit")
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = newHabitTitle,
                            onValueChange = {
                                newHabitTitle = it
                            },
                            label = {
                                Text("Habit Name")
                            },
                            placeholder = {
                                Text("e.g. Morning Exercise")
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = newHabitDescription,
                            onValueChange = {
                                newHabitDescription = it
                            },
                            label = {
                                Text("Description (Optional)")
                            },
                            placeholder = {
                                Text("Describe your habit")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 3
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (newHabitTitle.isNotBlank()) {
                                habits.add(
                                    HabitUi(
                                        title = newHabitTitle.trim(),
                                        description = newHabitDescription.trim()
                                    )
                                )

                                showAddHabitDialog = false
                            }
                        },
                        enabled = newHabitTitle.isNotBlank()
                    ) {
                        Text("Create")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showAddHabitDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
        // Edit Habit Dialog
        if (showEditHabitDialog) {
            AlertDialog(
                onDismissRequest = {
                    showEditHabitDialog = false
                },
                title = {
                    Text("Edit Habit")
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = editHabitTitle,
                            onValueChange = {
                                editHabitTitle = it
                            },
                            label = {
                                Text("Habit Name")
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = editHabitDescription,
                            onValueChange = {
                                editHabitDescription = it
                            },
                            label = {
                                Text("Description (Optional)")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 3
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (
                                selectedHabitIndex in habits.indices &&
                                editHabitTitle.isNotBlank()
                            ) {
                                val currentHabit = habits[selectedHabitIndex]

                                habits[selectedHabitIndex] = currentHabit.copy(
                                    title = editHabitTitle.trim(),
                                    description = editHabitDescription.trim()
                                )

                                showEditHabitDialog = false
                            }
                        },
                        enabled = editHabitTitle.isNotBlank()
                    ) {
                        Text("Save")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showEditHabitDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
        // Delete Habit Dialog
        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = {
                    showDeleteDialog = false
                },
                title = {
                    Text("Delete Habit?")
                },
                text = {
                    Text("This habit will be permanently removed from your list.")
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (selectedHabitIndex in habits.indices) {
                                habits.removeAt(selectedHabitIndex)
                            }

                            showDeleteDialog = false
                        }
                    ) {
                        Text(
                            "Delete",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showDeleteDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HabitScreenPreview() {
    ReclaimTheme {
        HabitScreen()
    }
}

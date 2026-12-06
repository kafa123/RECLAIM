
package com.example..reclaim.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "habit_logs")
data class HabitLogEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val habitId: Long,

    val completedAt: Long = System.currentTimeMillis(),

    val note: String? = null
)

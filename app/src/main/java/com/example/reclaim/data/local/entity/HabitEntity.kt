package com.example..reclaim.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val frequencyType: String = "Daily",
    val frequencyInterval: Int = 1,
    val lastCompletedAt: Long? = null,
    val nextDueAt: Long? = null,
    val isActive: Boolean = true,

)
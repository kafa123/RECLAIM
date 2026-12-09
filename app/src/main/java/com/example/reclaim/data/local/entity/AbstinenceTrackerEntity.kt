
package com.example.reclaim.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "abstinence_tracker")
data class AbstinenceTrackerEntity(

    @PrimaryKey
    val id: Int = 1,

    val startedAt: Long = System.currentTimeMillis(),

    val longestStreak: Long = 0,

    val lastRelapseAt: Long? = null,

    val isActive: Boolean = true
)

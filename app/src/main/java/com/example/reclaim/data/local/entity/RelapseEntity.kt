
package com.example.reclaim.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "relapse_records")
data class RelapseEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val occurredAt: Long = System.currentTimeMillis(),

    val trigger: String = "",

    val mood: String = "",

    val note: String? = null
)

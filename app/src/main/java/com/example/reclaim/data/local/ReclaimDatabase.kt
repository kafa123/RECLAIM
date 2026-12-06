package com.example.reclaim.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.HabitEntity
import com.example.HabitLogEntity
import com.example.reclaim.data.local.dao.HabitDao
import com.example.reclaim.data.local.dao.HabitLogDao


@Database(
    entities = [
        HabitEntity::class,
        HabitLogEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class ReclaimDatabase : RoomDatabase() {

    abstract fun habitDao(): HabitDao

    abstract fun habitLogDao(): HabitLogDao
}
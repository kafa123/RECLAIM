package com.example.reclaim.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase

import com.example.reclaim.data.local.dao.HabitDao
import com.example.reclaim.data.local.dao.HabitLogDao
import com.example.reclaim.data.local.entity.HabitEntity
import com.example.reclaim.data.local.entity.HabitLogEntity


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
package com.example.reclaim.data.local

import androidx.room3.AutoMigration
import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.reclaim.data.local.dao.AbstinenceTrackerDao

import com.example.reclaim.data.local.dao.HabitDao
import com.example.reclaim.data.local.dao.HabitLogDao
import com.example.reclaim.data.local.dao.RelapseDao
import com.example.reclaim.data.local.entity.AbstinenceTrackerEntity
import com.example.reclaim.data.local.entity.HabitEntity
import com.example.reclaim.data.local.entity.HabitLogEntity
import com.example.reclaim.data.local.entity.RelapseEntity


@Database(
    entities = [
        HabitEntity::class,
        HabitLogEntity::class,
        AbstinenceTrackerEntity::class,
        RelapseEntity::class
    ],
    version = 2,
    exportSchema = true,
    autoMigrations = [
        AutoMigration(from = 1, to = 2)
    ]
)
abstract class ReclaimDatabase : RoomDatabase() {

    abstract fun habitDao(): HabitDao

    abstract fun habitLogDao(): HabitLogDao
    abstract fun abstinenceTrackerDao(): AbstinenceTrackerDao
    abstract fun relapseDao(): RelapseDao
}
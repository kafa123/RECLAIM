
package com.example.reclaim.data.local

import android.content.Context
import androidx.room3.Room
import androidx.room3.migration.Migration
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

object DatabaseProvider {

    @Volatile
    private var INSTANCE: ReclaimDatabase? = null

    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override suspend fun migrate(connection: SQLiteConnection) {

            connection.execSQL("""
                CREATE TABLE IF NOT EXISTS abstinence_tracker (
                    id INTEGER NOT NULL PRIMARY KEY,
                    startedAt INTEGER NOT NULL,
                    longestStreak INTEGER NOT NULL,
                    lastRelapseAt INTEGER,
                    isActive INTEGER NOT NULL
                )
            """)

            connection.execSQL("""
                CREATE TABLE IF NOT EXISTS relapse_records (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    occurredAt INTEGER NOT NULL,
                    trigger TEXT NOT NULL,
                    mood TEXT NOT NULL,
                    note TEXT
                )
            """)
        }
    }

    fun getDatabase(context: Context): ReclaimDatabase {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder<ReclaimDatabase>(
                context.applicationContext,
                "reclaim_database"
            )
                .setDriver(BundledSQLiteDriver())
                .addMigrations(MIGRATION_1_2)
                .build()
                .also {
                    INSTANCE = it
                }
        }
    }
}

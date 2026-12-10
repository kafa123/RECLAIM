
package com.example.reclaim.data.local

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver

object DatabaseProvider {

    @Volatile
    private var INSTANCE: ReclaimDatabase? = null

    fun getDatabase(context: Context): ReclaimDatabase {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder<ReclaimDatabase>(
                context.applicationContext,
                "reclaim_database"
            )
                .setDriver(BundledSQLiteDriver())
                .build()
                .also {
                    INSTANCE = it
                }
        }
    }
}


package com.example.reclaim.data.repository

import androidx.room3.withWriteTransaction
import com.example.reclaim.data.local.ReclaimDatabase
import com.example.reclaim.data.local.dao.AbstinenceTrackerDao
import com.example.reclaim.data.local.dao.RelapseDao
import com.example.reclaim.data.local.entity.AbstinenceTrackerEntity
import com.example.reclaim.data.local.entity.RelapseEntity
import kotlinx.coroutines.flow.Flow

class RelapseRepository(
    private val database: ReclaimDatabase,
    private val trackerDao: AbstinenceTrackerDao,
    private val relapseDao: RelapseDao
) {
    fun observeTracker(): Flow<AbstinenceTrackerEntity?> {
        return trackerDao.observeTracker()
    }

    fun observeRelapses(): Flow<List<RelapseEntity>> {
        return relapseDao.observeAllRelapses()
    }

    suspend fun getRelapseCount(): Int {
        return relapseDao.getRelapseCount()
    }

    suspend fun startTracking() {
        val tracker = trackerDao.getTracker()

        if (tracker == null) {
            trackerDao.insertTracker(
                AbstinenceTrackerEntity()
            )
        }
    }

    suspend fun recordRelapse(
        trigger: String,
        mood: String,
        note: String? = null
    ) {
        database.withWriteTransaction {
            val now = System.currentTimeMillis()

            val tracker = trackerDao.getTracker()
                ?: AbstinenceTrackerEntity(
                    startedAt = now
                )

            val referenceTime =
                tracker.lastRelapseAt ?: tracker.startedAt

            val elapsedDays = ((now - referenceTime) / 86_400_000L)
                .coerceAtLeast(0L)

            relapseDao.insertRelapse(
                RelapseEntity(
                    occurredAt = now,
                    trigger = trigger,
                    mood = mood,
                    note = note
                )
            )

            trackerDao.insertTracker(
                tracker.copy(
                    longestStreak = maxOf(
                        tracker.longestStreak,
                        elapsedDays
                    ),
                    lastRelapseAt = now
                )
            )
        }
    }
}

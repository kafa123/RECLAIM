
package com.example.reclaim.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.example.reclaim.data.local.entity.AbstinenceTrackerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AbstinenceTrackerDao {

    @Query("SELECT * FROM abstinence_tracker WHERE id = 1")
    fun observeTracker(): Flow<AbstinenceTrackerEntity?>

    @Query("SELECT * FROM abstinence_tracker WHERE id = 1")
    suspend fun getTracker(): AbstinenceTrackerEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTracker(tracker: AbstinenceTrackerEntity)

    @Update
    suspend fun updateTracker(tracker: AbstinenceTrackerEntity)
}

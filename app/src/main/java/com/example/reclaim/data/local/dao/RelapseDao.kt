
package com.example.reclaim.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import com.example.reclaim.data.local.entity.RelapseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RelapseDao {

    @Query("SELECT * FROM relapse_records ORDER BY occurredAt DESC")
    fun observeAllRelapses(): Flow<List<RelapseEntity>>

    @Insert
    suspend fun insertRelapse(relapse: RelapseEntity): Long

    @Query("SELECT COUNT(*) FROM relapse_records")
    suspend fun getRelapseCount(): Int

    @Query("SELECT MAX(occurredAt) FROM relapse_records")
    suspend fun getLastRelapseAt(): Long?
}

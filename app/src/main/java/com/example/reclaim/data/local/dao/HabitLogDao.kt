
package com.example.reclaim.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import com.example.reclaim.data.local.entity.HabitLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitLogDao {

    // Mengamati seluruh riwayat penyelesaian
    @Query("""
        SELECT * FROM habit_logs
        WHERE habitId = :habitId
        ORDER BY completedAt DESC
    """)
    fun observeLogsByHabit(habitId: Long): Flow<List<HabitLogEntity>>

    // Mengambil seluruh riwayat penyelesaian
    @Query("""
        SELECT * FROM habit_logs
        ORDER BY completedAt DESC
    """)
    fun observeAllLogs(): Flow<List<HabitLogEntity>>

    // Mencatat penyelesaian kebiasaan
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertLog(log: HabitLogEntity): Long

    // Menghapus satu catatan penyelesaian
    @Delete
    suspend fun deleteLog(log: HabitLogEntity): Int

    // Menghitung jumlah penyelesaian suatu kebiasaan
    @Query("""
        SELECT COUNT(*) FROM habit_logs
        WHERE habitId = :habitId
    """)
    suspend fun countLogsByHabit(habitId: Long): Int
}

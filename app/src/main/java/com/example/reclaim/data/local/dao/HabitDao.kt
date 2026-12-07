
package com.example.reclaim.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update

import com.example.reclaim.data.local.entity.HabitEntity

import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {

    // Mengambil semua kebiasaan yang aktif
    @Query("""
        SELECT * FROM habits
        WHERE isActive = 1
        ORDER BY createdAt DESC
    """)
    fun observeActiveHabits(): Flow<List<HabitEntity>>

    // Mengambil satu kebiasaan berdasarkan ID
    @Query("SELECT * FROM habits WHERE id = :habitId")
    suspend fun getHabitById(habitId: Long): HabitEntity?

    // Menambahkan kebiasaan baru
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertHabit(habit: HabitEntity): Long

    // Memperbarui kebiasaan
    @Update
    suspend fun updateHabit(habit: HabitEntity): Int

    // Menghapus kebiasaan
    @Delete
    suspend fun deleteHabit(habit: HabitEntity): Int
}

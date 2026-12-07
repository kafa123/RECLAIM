package com.example.reclaim.data.repository


import com.example.reclaim.data.local.dao.HabitDao
import com.example.reclaim.data.local.entity.HabitEntity

import kotlinx.coroutines.flow.Flow

class HabitRepository(
    private val habitDao: HabitDao
) {

    fun observeActiveHabits(): Flow<List<HabitEntity>> {
        return habitDao.observeActiveHabits()
    }

    suspend fun getHabitById(habitId: Long): HabitEntity? {
        return habitDao.getHabitById(habitId)
    }

    suspend fun addHabit(habit: HabitEntity): Long {
        return habitDao.insertHabit(habit)
    }

    suspend fun updateHabit(habit: HabitEntity): Int {
        return habitDao.updateHabit(habit)
    }

    suspend fun deleteHabit(habit: HabitEntity): Int {
        return habitDao.deleteHabit(habit)
    }
}
package com.example.reclaim.feature.habits

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reclaim.data.local.entity.HabitEntity


import com.example.reclaim.data.repository.HabitRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HabitViewModel(
    private val repository: HabitRepository
) : ViewModel() {

    // Mengamati daftar habit dari database
    val habits = repository.observeActiveHabits()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    // Menambahkan habit baru
    fun addHabit(
        title: String,
        description: String,
        frequencyIntervalDays: Int = 1
    ) {
        if (title.isBlank()) return

        viewModelScope.launch {
            repository.addHabit(
                HabitEntity(
                    title = title.trim(),
                    description = description.trim(),
                    frequencyInterval = frequencyIntervalDays
                )
            )
        }
    }

    // Mengubah habit
    fun updateHabit(habit: HabitEntity) {
        viewModelScope.launch {
            repository.updateHabit(habit)
        }
    }

    // Menghapus habit
    fun deleteHabit(habit: HabitEntity) {
        viewModelScope.launch {
            repository.deleteHabit(habit)
        }
    }
}

package com.example.reclaim.ui.relapse

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reclaim.data.local.entity.AbstinenceTrackerEntity
import com.example.reclaim.data.local.entity.RelapseEntity
import com.example.reclaim.data.repository.RelapseRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RelapseViewModel(
    private val repository: RelapseRepository
) : ViewModel() {

    val tracker: StateFlow<AbstinenceTrackerEntity?> =
        repository.observeTracker().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )

    val relapses: StateFlow<List<RelapseEntity>> =
        repository.observeRelapses().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun calculateCurrentStreak(
        now: Long = System.currentTimeMillis()
    ): Long {
        val trackerData = tracker.value

        if (trackerData == null || !trackerData.isActive) {
            return 0L
        }

        val referenceTime =
            trackerData.lastRelapseAt ?: trackerData.startedAt

        return ((now - referenceTime) / 86_400_000L)
            .coerceAtLeast(0L)
    }

    fun startTracking() {
        viewModelScope.launch {
            repository.startTracking()
        }
    }

    fun recordRelapse(
        trigger: String,
        mood: String,
        note: String? = null
    ) {
        viewModelScope.launch {
            repository.recordRelapse(
                trigger = trigger,
                mood = mood,
                note = note
            )
        }
    }
}

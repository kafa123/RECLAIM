
package com.example.reclaim.ui.relapse

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.reclaim.data.repository.RelapseRepository

class RelapseViewModelFactory(
    private val repository: RelapseRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(RelapseViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RelapseViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}

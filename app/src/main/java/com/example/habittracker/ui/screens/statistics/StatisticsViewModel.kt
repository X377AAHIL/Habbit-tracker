package com.example.habittracker.ui.screens.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.domain.repository.HabitRepository
import com.example.habittracker.domain.usecase.HabitStatistics
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val repository: HabitRepository
) : ViewModel() {

    val state: StateFlow<StatisticsState> = combine(
        repository.getAllHabits(),
        repository.getAllHabitEntries()
    ) { habits, entries ->
        val bestStreak = habits.maxOfOrNull { habit ->
            HabitStatistics.calculateCurrentStreak(entries.filter { it.habitId == habit.id })
        } ?: 0

        val totalCompletions = entries.count { it.isCompleted }

        StatisticsState(
            totalHabits = habits.size,
            totalCompletions = totalCompletions,
            bestStreak = bestStreak
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StatisticsState()
    )
}

data class StatisticsState(
    val totalHabits: Int = 0,
    val totalCompletions: Int = 0,
    val bestStreak: Int = 0
)

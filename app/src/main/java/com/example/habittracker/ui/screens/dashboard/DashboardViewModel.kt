package com.example.habittracker.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.model.HabitEntry
import com.example.habittracker.domain.repository.HabitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: HabitRepository
) : ViewModel() {

    private val currentDate = MutableStateFlow(LocalDate.now())

    val state: StateFlow<DashboardState> = combine(
        repository.getAllHabits(),
        currentDate.flatMapLatest { date -> repository.getHabitEntriesForDate(date) },
        currentDate
    ) { habits, entries, date ->
        DashboardState(
            habits = habits,
            entries = entries,
            currentDate = date,
            gamificationPoints = entries.count { it.isCompleted } * 10
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardState(isLoading = true)
    )

    fun toggleHabitCompletion(habitId: Long) {
        viewModelScope.launch {
            repository.toggleHabitCompletion(habitId, currentDate.value)
        }
    }
}

data class DashboardState(
    val habits: List<Habit> = emptyList(),
    val entries: List<HabitEntry> = emptyList(),
    val currentDate: LocalDate = LocalDate.now(),
    val gamificationPoints: Int = 0,
    val isLoading: Boolean = false
)

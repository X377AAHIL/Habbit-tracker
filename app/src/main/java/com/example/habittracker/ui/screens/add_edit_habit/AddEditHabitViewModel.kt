package com.example.habittracker.ui.screens.add_edit_habit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.model.HabitFrequency
import com.example.habittracker.domain.repository.HabitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AddEditHabitViewModel @Inject constructor(
    private val repository: HabitRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddEditHabitState())
    val state: StateFlow<AddEditHabitState> = _state.asStateFlow()
    
    fun onEvent(event: AddEditHabitEvent) {
        when (event) {
            is AddEditHabitEvent.EnteredName -> _state.value = _state.value.copy(name = event.name)
            is AddEditHabitEvent.EnteredDescription -> _state.value = _state.value.copy(description = event.description)
            is AddEditHabitEvent.SelectedCategory -> _state.value = _state.value.copy(category = event.category)
            is AddEditHabitEvent.SelectedPriority -> _state.value = _state.value.copy(priority = event.priority)
            AddEditHabitEvent.SaveHabit -> saveHabit()
        }
    }

    private fun saveHabit() {
        viewModelScope.launch {
            val habit = Habit(
                name = _state.value.name,
                description = _state.value.description,
                category = _state.value.category,
                frequency = HabitFrequency.DAILY,
                customDays = emptyList(),
                target = 1,
                priority = _state.value.priority,
                createdAt = System.currentTimeMillis()
            )
            repository.insertHabit(habit)
        }
    }
}

data class AddEditHabitState(
    val name: String = "",
    val description: String = "",
    val category: String = "Health",
    val priority: Int = 2 // Medium
)

sealed class AddEditHabitEvent {
    data class EnteredName(val name: String) : AddEditHabitEvent()
    data class EnteredDescription(val description: String) : AddEditHabitEvent()
    data class SelectedCategory(val category: String) : AddEditHabitEvent()
    data class SelectedPriority(val priority: Int) : AddEditHabitEvent()
    object SaveHabit : AddEditHabitEvent()
}

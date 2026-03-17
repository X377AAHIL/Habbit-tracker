package com.example.habittracker.domain.repository

import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.model.HabitEntry
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow

interface HabitRepository {
    suspend fun insertHabit(habit: Habit): Long
    suspend fun updateHabit(habit: Habit)
    suspend fun deleteHabit(habit: Habit)
    fun getAllHabits(): Flow<List<Habit>>
    suspend fun getHabitById(id: Long): Habit?
    
    suspend fun insertHabitEntry(entry: HabitEntry): Long
    suspend fun toggleHabitCompletion(habitId: Long, date: LocalDate)
    
    fun getHabitEntriesForHabit(habitId: Long): Flow<List<HabitEntry>>
    fun getHabitEntriesForDate(date: LocalDate): Flow<List<HabitEntry>>
    fun getAllHabitEntries(): Flow<List<HabitEntry>>
}

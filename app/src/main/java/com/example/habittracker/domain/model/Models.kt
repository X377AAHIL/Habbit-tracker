package com.example.habittracker.domain.model

import java.time.LocalDate

data class Habit(
    val id: Long = 0,
    val name: String,
    val description: String,
    val category: String,
    val frequency: HabitFrequency,
    val customDays: List<Int>, // 1 = Monday, 7 = Sunday
    val target: Int,
    val priority: Int, // 1 low, 2 medium, 3 high
    val createdAt: Long
)

enum class HabitFrequency {
    DAILY, WEEKLY, SPECIFIC_DAYS
}

data class HabitEntry(
    val id: Long = 0,
    val habitId: Long,
    val date: LocalDate,
    val isCompleted: Boolean
)

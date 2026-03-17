package com.example.habittracker.data.mapper

import com.example.habittracker.data.local.HabitEntity
import com.example.habittracker.data.local.HabitEntryEntity
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.model.HabitEntry
import com.example.habittracker.domain.model.HabitFrequency

fun HabitEntity.toDomain(): Habit {
    return Habit(
        id = id,
        name = name,
        description = description,
        category = category,
        frequency = HabitFrequency.valueOf(frequency),
        customDays = customDays.split(",").filter { it.isNotEmpty() }.map { it.toInt() },
        target = target,
        priority = priority,
        createdAt = createdAt
    )
}

fun Habit.toEntity(): HabitEntity {
    return HabitEntity(
        id = id,
        name = name,
        description = description,
        category = category,
        frequency = frequency.name,
        customDays = customDays.joinToString(","),
        target = target,
        priority = priority,
        createdAt = createdAt
    )
}

fun HabitEntryEntity.toDomain(): HabitEntry {
    return HabitEntry(
        id = id,
        habitId = habitId,
        date = date,
        isCompleted = isCompleted
    )
}

fun HabitEntry.toEntity(): HabitEntryEntity {
    return HabitEntryEntity(
        id = id,
        habitId = habitId,
        date = date,
        isCompleted = isCompleted
    )
}

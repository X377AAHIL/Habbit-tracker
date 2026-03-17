package com.example.habittracker.data.repository

import com.example.habittracker.data.local.HabitDao
import com.example.habittracker.data.local.HabitEntryEntity
import com.example.habittracker.data.mapper.toDomain
import com.example.habittracker.data.mapper.toEntity
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.model.HabitEntry
import com.example.habittracker.domain.repository.HabitRepository
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HabitRepositoryImpl(
    private val dao: HabitDao
) : HabitRepository {

    override suspend fun insertHabit(habit: Habit): Long {
        return dao.insertHabit(habit.toEntity())
    }

    override suspend fun updateHabit(habit: Habit) {
        dao.updateHabit(habit.toEntity())
    }

    override suspend fun deleteHabit(habit: Habit) {
        dao.deleteHabit(habit.toEntity())
    }

    override fun getAllHabits(): Flow<List<Habit>> {
        return dao.getAllHabits().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getHabitById(id: Long): Habit? {
        return dao.getHabitById(id)?.toDomain()
    }

    override suspend fun insertHabitEntry(entry: HabitEntry): Long {
        return dao.insertHabitEntry(entry.toEntity())
    }

    override suspend fun toggleHabitCompletion(habitId: Long, date: LocalDate) {
        val existingEntry = dao.getHabitEntry(habitId, date)
        if (existingEntry != null) {
            dao.insertHabitEntry(existingEntry.copy(isCompleted = !existingEntry.isCompleted))
        } else {
            dao.insertHabitEntry(
                HabitEntryEntity(
                    habitId = habitId,
                    date = date,
                    isCompleted = true
                )
            )
        }
    }

    override fun getHabitEntriesForHabit(habitId: Long): Flow<List<HabitEntry>> {
        return dao.getHabitEntriesForHabit(habitId).map { entries ->
            entries.map { it.toDomain() }
        }
    }

    override fun getHabitEntriesForDate(date: LocalDate): Flow<List<HabitEntry>> {
        return dao.getHabitEntriesForDate(date).map { entries ->
            entries.map { it.toDomain() }
        }
    }

    override fun getAllHabitEntries(): Flow<List<HabitEntry>> {
        return dao.getAllHabitEntries().map { entries ->
            entries.map { it.toDomain() }
        }
    }
}

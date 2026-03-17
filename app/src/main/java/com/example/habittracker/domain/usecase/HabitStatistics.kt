package com.example.habittracker.domain.usecase

import com.example.habittracker.domain.model.HabitEntry
import java.time.LocalDate

object HabitStatistics {
    fun calculateCurrentStreak(entries: List<HabitEntry>, today: LocalDate = LocalDate.now()): Int {
        val sortedDates = entries.filter { it.isCompleted }.map { it.date }.sortedDescending()
        if (sortedDates.isEmpty()) return 0
        
        var streak = 0
        var currentDate = today
        
        if (!sortedDates.contains(today)) {
             if (sortedDates.contains(today.minusDays(1))) {
                 currentDate = today.minusDays(1)
             } else {
                 return 0
             }
        }
        
        for (date in sortedDates) {
            if (date == currentDate) {
                streak++
                currentDate = currentDate.minusDays(1)
            } else if (date.isBefore(currentDate)) {
                break
            }
        }
        return streak
    }
}

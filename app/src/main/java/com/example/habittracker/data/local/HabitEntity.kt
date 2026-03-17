package com.example.habittracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val category: String, // Health, Study, Fitness, etc.
    val frequency: String, // DAILY, WEEKLY, SPECIFIC_DAYS
    val customDays: String, // Comma separated days like "MON,TUE,WED"
    val target: Int,
    val priority: Int, // 1 (Low), 2 (Medium), 3 (High)
    val createdAt: Long = System.currentTimeMillis()
)

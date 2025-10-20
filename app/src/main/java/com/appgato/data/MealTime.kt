package com.appgato.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "meal_times")
data class MealTime(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val hour: Int,
    val minute: Int,
    val enabled: Boolean = true
)

package com.appgato.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface MealTimeDao {
    @Query("SELECT * FROM meal_times ORDER BY hour, minute")
    fun getAllMealTimes(): LiveData<List<MealTime>>
    
    @Query("SELECT * FROM meal_times ORDER BY hour, minute")
    suspend fun getAllMealTimesList(): List<MealTime>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(mealTime: MealTime): Long
    
    @Update
    suspend fun update(mealTime: MealTime)
    
    @Delete
    suspend fun delete(mealTime: MealTime)
    
    @Query("DELETE FROM meal_times")
    suspend fun deleteAll()
}

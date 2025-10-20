package com.appgato.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface DailyLogDao {
    @Query("SELECT * FROM daily_logs ORDER BY timestamp DESC LIMIT 7")
    fun getAllLogs(): LiveData<List<DailyLog>>
    
    @Query("SELECT * FROM daily_logs ORDER BY timestamp DESC LIMIT 7")
    suspend fun getAllLogsList(): List<DailyLog>
    
    @Query("SELECT * FROM daily_logs WHERE date = :date LIMIT 1")
    suspend fun getLogByDate(date: String): DailyLog?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: DailyLog)
    
    @Update
    suspend fun update(log: DailyLog)
    
    @Delete
    suspend fun delete(log: DailyLog)
    
    @Query("DELETE FROM daily_logs WHERE id NOT IN (SELECT id FROM daily_logs ORDER BY timestamp DESC LIMIT 7)")
    suspend fun deleteOldLogs()
    
    @Query("SELECT COUNT(*) FROM daily_logs")
    suspend fun getLogCount(): Int
}

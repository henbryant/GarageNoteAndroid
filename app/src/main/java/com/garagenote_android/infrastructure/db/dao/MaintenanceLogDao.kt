package com.garagenote_android.infrastructure.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.garagenote_android.infrastructure.db.entity.MaintenanceLogEntity

@Dao
interface MaintenanceLogDao {
    @Query("SELECT * FROM maintenance_logs ORDER BY date DESC")
    suspend fun list(): List<MaintenanceLogEntity>

    @Query("SELECT * FROM maintenance_logs WHERE id = :id LIMIT 1")
    suspend fun get(id: String): MaintenanceLogEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: MaintenanceLogEntity)

    @Update
    suspend fun update(entity: MaintenanceLogEntity)

    @Delete
    suspend fun delete(entity: MaintenanceLogEntity)
}

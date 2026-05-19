package com.garagenote_android.infrastructure.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.garagenote_android.infrastructure.db.entity.FuelLogEntity

@Dao
interface FuelLogDao {
    @Query("SELECT * FROM fuel_logs ORDER BY date DESC")
    suspend fun list(): List<FuelLogEntity>

    @Query("SELECT * FROM fuel_logs WHERE id = :id LIMIT 1")
    suspend fun get(id: String): FuelLogEntity?

    @Query("SELECT * FROM fuel_logs WHERE date <= :date ORDER BY date DESC, created_at DESC LIMIT 1")
    suspend fun getLatestUpToDate(date: java.time.LocalDate): FuelLogEntity?

    @Query("SELECT * FROM fuel_logs WHERE date <= :date AND id != :id ORDER BY date DESC, created_at DESC LIMIT 1")
    suspend fun getLatestUpToDateExcludingId(date: java.time.LocalDate, id: String): FuelLogEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: FuelLogEntity)

    @Update
    suspend fun update(entity: FuelLogEntity)

    @Delete
    suspend fun delete(entity: FuelLogEntity)
}

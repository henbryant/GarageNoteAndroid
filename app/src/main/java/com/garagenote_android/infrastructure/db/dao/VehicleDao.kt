package com.garagenote_android.infrastructure.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.garagenote_android.infrastructure.db.entity.VehicleEntity

@Dao
interface VehicleDao {
    @Query("SELECT * FROM vehicles LIMIT 1")
    suspend fun getSingle(): VehicleEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: VehicleEntity)

    @Update
    suspend fun update(entity: VehicleEntity)
}

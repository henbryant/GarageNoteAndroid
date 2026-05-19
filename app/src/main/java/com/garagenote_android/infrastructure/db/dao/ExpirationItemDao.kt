package com.garagenote_android.infrastructure.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.garagenote_android.infrastructure.db.entity.ExpirationItemEntity

@Dao
interface ExpirationItemDao {
    @Query("SELECT * FROM expiration_items")
    suspend fun list(): List<ExpirationItemEntity>

    @Query("SELECT * FROM expiration_items WHERE type = :type LIMIT 1")
    suspend fun getByType(type: String): ExpirationItemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: ExpirationItemEntity)
}

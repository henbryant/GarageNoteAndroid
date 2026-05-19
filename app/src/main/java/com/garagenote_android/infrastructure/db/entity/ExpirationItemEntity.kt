package com.garagenote_android.infrastructure.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalDateTime

@Entity(
    tableName = "expiration_items",
    indices = [Index(value = ["type"], unique = true)]
)
data class ExpirationItemEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,
    @ColumnInfo(name = "type")
    val type: String,
    @ColumnInfo(name = "expiration_date")
    val expirationDate: LocalDate,
    @ColumnInfo(name = "reminder_date")
    val reminderDate: LocalDate,
    @ColumnInfo(name = "created_at")
    val createdAt: LocalDateTime
)

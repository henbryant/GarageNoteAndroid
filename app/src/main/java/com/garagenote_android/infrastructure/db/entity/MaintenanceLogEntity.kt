package com.garagenote_android.infrastructure.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalDateTime

@Entity(
    tableName = "maintenance_logs",
    indices = [Index(value = ["date"])]
)
data class MaintenanceLogEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,
    @ColumnInfo(name = "maintenance_type")
    val maintenanceType: String,
    @ColumnInfo(name = "date")
    val date: LocalDate,
    @ColumnInfo(name = "mileage")
    val mileage: Int,
    @ColumnInfo(name = "cost")
    val cost: Int,
    @ColumnInfo(name = "memo")
    val memo: String?,
    @ColumnInfo(name = "photo_uri")
    val photoUri: String?,
    @ColumnInfo(name = "created_at")
    val createdAt: LocalDateTime
)

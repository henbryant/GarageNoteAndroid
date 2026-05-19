package com.garagenote_android.infrastructure.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalDateTime

@Entity(
    tableName = "fuel_logs",
    indices = [Index(value = ["date"])]
)
data class FuelLogEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,
    @ColumnInfo(name = "date")
    val date: LocalDate,
    @ColumnInfo(name = "mileage")
    val mileage: Int,
    @ColumnInfo(name = "fuel_amount")
    val fuelAmount: Double,
    @ColumnInfo(name = "fuel_cost")
    val fuelCost: Int,
    @ColumnInfo(name = "fuel_type")
    val fuelType: String,
    @ColumnInfo(name = "fuel_efficiency")
    val fuelEfficiency: Double?,
    @ColumnInfo(name = "created_at")
    val createdAt: LocalDateTime
)

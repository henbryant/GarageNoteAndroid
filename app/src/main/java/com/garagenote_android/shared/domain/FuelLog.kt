package com.garagenote_android.shared.domain

import java.time.LocalDate
import java.time.LocalDateTime

data class FuelLog(
    val id: String,
    val date: LocalDate,
    val mileage: Int,
    val fuelAmount: Double,
    val fuelCost: Int,
    val fuelType: FuelType,
    val fuelEfficiency: Double?,
    val createdAt: LocalDateTime
)

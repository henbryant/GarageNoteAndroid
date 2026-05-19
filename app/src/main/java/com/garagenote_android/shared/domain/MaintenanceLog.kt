package com.garagenote_android.shared.domain

import java.time.LocalDate
import java.time.LocalDateTime

data class MaintenanceLog(
    val id: String,
    val maintenanceType: String,
    val date: LocalDate,
    val mileage: Int,
    val cost: Int,
    val memo: String?,
    val photoUri: String?,
    val createdAt: LocalDateTime
)

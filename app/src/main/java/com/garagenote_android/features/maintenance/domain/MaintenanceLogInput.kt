package com.garagenote_android.features.maintenance.domain

import java.time.LocalDate

data class MaintenanceLogInput(
    val maintenanceType: String,
    val date: LocalDate,
    val mileage: Int,
    val cost: Int,
    val memo: String?,
    val photoUri: String?
)

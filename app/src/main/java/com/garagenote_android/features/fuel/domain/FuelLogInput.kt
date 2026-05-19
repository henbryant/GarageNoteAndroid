package com.garagenote_android.features.fuel.domain

import com.garagenote_android.shared.domain.FuelType
import java.time.LocalDate

data class FuelLogInput(
    val date: LocalDate,
    val mileage: Int,
    val fuelAmount: Double,
    val fuelCost: Int,
    val fuelType: FuelType
)

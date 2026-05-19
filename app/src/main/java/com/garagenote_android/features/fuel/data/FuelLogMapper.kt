package com.garagenote_android.features.fuel.data

import com.garagenote_android.infrastructure.db.entity.FuelLogEntity
import com.garagenote_android.shared.domain.FuelLog
import com.garagenote_android.shared.domain.FuelType

fun FuelLogEntity.toDomain(): FuelLog =
    FuelLog(
        id = id,
        date = date,
        mileage = mileage,
        fuelAmount = fuelAmount,
        fuelCost = fuelCost,
        fuelType = FuelType.valueOf(fuelType),
        fuelEfficiency = fuelEfficiency,
        createdAt = createdAt
    )

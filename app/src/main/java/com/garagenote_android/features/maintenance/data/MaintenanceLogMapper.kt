package com.garagenote_android.features.maintenance.data

import com.garagenote_android.infrastructure.db.entity.MaintenanceLogEntity
import com.garagenote_android.shared.domain.MaintenanceLog

fun MaintenanceLogEntity.toDomain(): MaintenanceLog =
    MaintenanceLog(
        id = id,
        maintenanceType = maintenanceType,
        date = date,
        mileage = mileage,
        cost = cost,
        memo = memo,
        photoUri = photoUri,
        createdAt = createdAt
    )

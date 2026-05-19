package com.garagenote_android.shared.domain

enum class ExpirationType {
    VEHICLE_INSPECTION,
    INSURANCE,
    TIRE_REPLACEMENT
}

fun ExpirationType.displayName(): String =
    when (this) {
        ExpirationType.VEHICLE_INSPECTION -> "車検日"
        ExpirationType.INSURANCE -> "保険"
        ExpirationType.TIRE_REPLACEMENT -> "タイヤ交換"
    }

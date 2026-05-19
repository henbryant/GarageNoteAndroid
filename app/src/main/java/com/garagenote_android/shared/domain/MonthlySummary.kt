package com.garagenote_android.shared.domain

import java.time.YearMonth

data class MonthlySummary(
    val month: YearMonth,
    val fuelCostTotal: Int,
    val maintenanceCostTotal: Int,
    val totalCost: Int,
    val fuelEfficiencyAvg: Double?
)

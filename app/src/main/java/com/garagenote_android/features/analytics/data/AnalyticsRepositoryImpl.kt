package com.garagenote_android.features.analytics.data

import com.garagenote_android.features.analytics.domain.AnalyticsRepository
import com.garagenote_android.infrastructure.db.dao.FuelLogDao
import com.garagenote_android.infrastructure.db.dao.MaintenanceLogDao
import com.garagenote_android.shared.domain.MonthlySummary
import java.time.YearMonth

class AnalyticsRepositoryImpl(
    private val fuelLogDao: FuelLogDao,
    private val maintenanceLogDao: MaintenanceLogDao
) : AnalyticsRepository {
    override suspend fun getMonthlySummary(month: YearMonth): MonthlySummary {
        val fuelLogs = fuelLogDao.list().filter { YearMonth.from(it.date) == month }
        val maintenanceLogs = maintenanceLogDao.list().filter { YearMonth.from(it.date) == month }
        val fuelCostTotal = fuelLogs.sumOf { it.fuelCost }
        val maintenanceCostTotal = maintenanceLogs.sumOf { it.cost }
        val efficiencies = fuelLogs.mapNotNull {
            if (it.fuelAmount <= 0.0) null else it.mileage.toDouble() / it.fuelAmount
        }.filter { it > 0.0 }
        val fuelEfficiencyAvg = if (efficiencies.isEmpty()) null else efficiencies.average()
        return MonthlySummary(
            month = month,
            fuelCostTotal = fuelCostTotal,
            maintenanceCostTotal = maintenanceCostTotal,
            totalCost = fuelCostTotal + maintenanceCostTotal,
            fuelEfficiencyAvg = fuelEfficiencyAvg
        )
    }

    override suspend fun getMonthlySeries(range: ClosedRange<YearMonth>): List<MonthlySummary> {
        val results = mutableListOf<MonthlySummary>()
        var current = range.start
        while (current <= range.endInclusive) {
            results.add(getMonthlySummary(current))
            current = current.plusMonths(1)
        }
        return results
    }
}

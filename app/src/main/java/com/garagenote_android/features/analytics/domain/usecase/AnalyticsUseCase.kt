package com.garagenote_android.features.analytics.domain.usecase

import com.garagenote_android.features.analytics.domain.AnalyticsRepository
import com.garagenote_android.shared.domain.MonthlySummary
import java.time.YearMonth

class AnalyticsUseCase(
    private val repository: AnalyticsRepository
) {
    suspend fun getMonthlySummary(month: YearMonth): MonthlySummary = repository.getMonthlySummary(month)

    suspend fun getMonthlySeries(range: ClosedRange<YearMonth>): List<MonthlySummary> =
        repository.getMonthlySeries(range)
}

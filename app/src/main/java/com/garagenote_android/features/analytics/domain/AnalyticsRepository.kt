package com.garagenote_android.features.analytics.domain

import com.garagenote_android.shared.domain.MonthlySummary
import java.time.YearMonth

interface AnalyticsRepository {
    suspend fun getMonthlySummary(month: YearMonth): MonthlySummary
    suspend fun getMonthlySeries(range: ClosedRange<YearMonth>): List<MonthlySummary>
}

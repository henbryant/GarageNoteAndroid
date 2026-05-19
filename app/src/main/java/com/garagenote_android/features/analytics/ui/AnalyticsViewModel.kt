package com.garagenote_android.features.analytics.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.garagenote_android.features.analytics.domain.usecase.AnalyticsUseCase
import com.garagenote_android.shared.domain.MonthlySummary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.YearMonth

class AnalyticsViewModel(
    private val useCase: AnalyticsUseCase
) : ViewModel() {
    private val _summary = MutableStateFlow<MonthlySummary?>(null)
    val summary: StateFlow<MonthlySummary?> = _summary.asStateFlow()

    fun load(month: YearMonth) {
        viewModelScope.launch {
            _summary.value = useCase.getMonthlySummary(month)
        }
    }
}

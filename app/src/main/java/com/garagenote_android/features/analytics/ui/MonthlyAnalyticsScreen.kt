package com.garagenote_android.features.analytics.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.garagenote_android.features.settings.ui.SettingsViewModel
import java.time.YearMonth

@Composable
fun MonthlyAnalyticsScreen(viewModelFactory: ViewModelProvider.Factory) {
    val viewModel: AnalyticsViewModel = viewModel(factory = viewModelFactory)
    val settingsViewModel: SettingsViewModel = viewModel(factory = viewModelFactory)
    val summary = viewModel.summary.collectAsState()
    val fuelUnitIsKmPerLiter = settingsViewModel.fuelUnitIsKmPerLiter.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.load(YearMonth.now())
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "月間分析", style = MaterialTheme.typography.titleMedium)
        val value = summary.value
        if (value == null) {
            Text(text = "データなし")
        } else {
            Text(text = "対象月: ${value.month}")
            Text(text = "給油合計: ¥${value.fuelCostTotal}")
            Text(text = "整備合計: ¥${value.maintenanceCostTotal}")
            Text(text = "合計: ¥${value.totalCost}")
            Text(text = "平均燃費: ${formatFuelEfficiency(value.fuelEfficiencyAvg, fuelUnitIsKmPerLiter.value)}")
        }
    }
}

private fun formatFuelEfficiency(value: Double?, isKmPerLiter: Boolean): String {
    if (value == null || value <= 0.0) return "-"
    return if (isKmPerLiter) {
        String.format("%.1f km/L", value)
    } else {
        String.format("%.1f L/100km", 100.0 / value)
    }
}

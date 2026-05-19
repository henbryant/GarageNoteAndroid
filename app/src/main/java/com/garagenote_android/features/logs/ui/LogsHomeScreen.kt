package com.garagenote_android.features.logs.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.garagenote_android.app.Routes
import com.garagenote_android.features.fuel.ui.FuelLogViewModel
import com.garagenote_android.features.maintenance.ui.MaintenanceLogViewModel
import com.garagenote_android.features.settings.ui.SettingsViewModel

@Composable
fun LogsHomeScreen(viewModelFactory: ViewModelProvider.Factory, navController: NavController) {
    val fuelViewModel: FuelLogViewModel = viewModel(factory = viewModelFactory)
    val maintenanceViewModel: MaintenanceLogViewModel = viewModel(factory = viewModelFactory)
    val settingsViewModel: SettingsViewModel = viewModel(factory = viewModelFactory)
    val fuelItems = fuelViewModel.items.collectAsState()
    val maintenanceItems = maintenanceViewModel.items.collectAsState()
    val fuelUnitIsKmPerLiter = settingsViewModel.fuelUnitIsKmPerLiter.collectAsState()

    LaunchedEffect(Unit) {
        fuelViewModel.load()
        maintenanceViewModel.load()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "給油記録", style = MaterialTheme.typography.titleMedium)
                Button(onClick = { navController.navigate(Routes.FuelCreate.route) }) {
                    Text("追加")
                }
            }
        }
        val efficiencyMap = computeEfficiencies(fuelItems.value)
        items(fuelItems.value) { item ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(Routes.FuelDetail.createRoute(item.id)) }
                    .padding(8.dp)
            ) {
                Text(text = "${item.date}  ${item.mileage}km")
                Text(text = "¥${item.fuelCost} / ${item.fuelAmount}L")
                val efficiency = efficiencyMap[item.id] ?: item.fuelEfficiency
                Text(text = "燃費: ${formatFuelEfficiency(efficiency, fuelUnitIsKmPerLiter.value)}")
                Text(text = "単価: ${formatUnitPrice(item.fuelCost, item.fuelAmount)}")
            }
            HorizontalDivider()
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "整備記録", style = MaterialTheme.typography.titleMedium)
                Button(onClick = { navController.navigate(Routes.MaintenanceCreate.route) }) {
                    Text("追加")
                }
            }
        }
        items(maintenanceItems.value) { item ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(Routes.MaintenanceDetail.createRoute(item.id)) }
                    .padding(8.dp)
            ) {
                Text(text = "${item.date}  ${item.maintenanceType}")
                Text(text = "¥${item.cost} / ${item.mileage}km")
            }
            HorizontalDivider()
        }
        item { Spacer(modifier = Modifier.height(24.dp)) }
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

private fun formatUnitPrice(cost: Int, amount: Double): String {
    if (amount <= 0.0) return "-"
    return String.format("%.0f円/L", cost / amount)
}

private fun computeEfficiencies(items: List<com.garagenote_android.shared.domain.FuelLog>): Map<String, Double?> {
    return items.associate { item ->
        val efficiency = if (item.fuelAmount <= 0.0) null else item.mileage.toDouble() / item.fuelAmount
        item.id to efficiency
    }
}

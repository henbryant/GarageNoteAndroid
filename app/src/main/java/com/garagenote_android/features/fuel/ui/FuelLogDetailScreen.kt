package com.garagenote_android.features.fuel.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import com.garagenote_android.features.settings.ui.SettingsViewModel

@Composable
fun FuelLogDetailScreen(
    viewModelFactory: ViewModelProvider.Factory,
    navController: NavController,
    id: String
) {
    val viewModel: FuelLogViewModel = viewModel(factory = viewModelFactory)
    val settingsViewModel: SettingsViewModel = viewModel(factory = viewModelFactory)
    val items = viewModel.items.collectAsState()
    val fuelUnitIsKmPerLiter = settingsViewModel.fuelUnitIsKmPerLiter.collectAsState()
    val item = items.value.find { it.id == id }
    val efficiencyMap = computeEfficiencies(items.value)

    LaunchedEffect(Unit) {
        if (items.value.isEmpty()) {
            viewModel.load()
        }
    }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "給油詳細")
        if (item == null) {
            Text(text = "データが見つかりません")
        } else {
            Text(text = "日付: ${item.date}")
            Text(text = "走行距離: ${item.mileage} km")
            Text(text = "給油量: ${item.fuelAmount} L")
            Text(text = "金額: ¥${item.fuelCost}")
            Text(text = "燃料種別: ${item.fuelType}")
            val efficiency = efficiencyMap[item.id] ?: item.fuelEfficiency
            Text(text = "燃費: ${formatFuelEfficiency(efficiency, fuelUnitIsKmPerLiter.value)}")
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { navController.popBackStack() }) { Text("戻る") }
            Button(onClick = { navController.navigate(Routes.FuelEdit.createRoute(id)) }) { Text("編集") }
            Button(onClick = {
                if (item != null) {
                    viewModel.delete(id)
                }
                navController.popBackStack()
            }) { Text("削除") }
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

private fun computeEfficiencies(items: List<com.garagenote_android.shared.domain.FuelLog>): Map<String, Double?> {
    return items.associate { item ->
        val efficiency = if (item.fuelAmount <= 0.0) null else item.mileage.toDouble() / item.fuelAmount
        item.id to efficiency
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@androidx.compose.ui.tooling.preview.Preview(showBackground = true, name = "FuelLogDetail Preview")
@Composable
fun FuelLogDetailScreenPreview() {
    // テーマは完全修飾名で呼び出しているので、ファイル上部の import を変更する必要はありません
    com.garagenote_android.ui.theme.GarageNoteAndroidTheme {
        // サンプルデータ
        val sampleItem = com.garagenote_android.shared.domain.FuelLog(
            id = "sample-1",
            date = java.time.LocalDate.of(2026, 5, 19),
            mileage = 12345,
            fuelAmount = 45.6,
            fuelCost = 6000,
            fuelType = com.garagenote_android.shared.domain.FuelType.REGULAR,
            fuelEfficiency = 27.0,
            createdAt = java.time.LocalDateTime.now()
        )

        val items = listOf(sampleItem)
        val efficiencyMap = computeEfficiencies(items)

        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "給油詳細")
            Text(text = "日付: ${sampleItem.date}")
            Text(text = "走行距離: ${sampleItem.mileage} km")
            Text(text = "給油量: ${sampleItem.fuelAmount} L")
            Text(text = "金額: ¥${sampleItem.fuelCost}")
            Text(text = "燃料種別: ${sampleItem.fuelType}")
            val efficiency = efficiencyMap[sampleItem.id] ?: sampleItem.fuelEfficiency
            Text(text = "燃費: ${formatFuelEfficiency(efficiency, /*isKmPerLiter=*/ true)}")

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { /* preview: no-op */ }) { Text("戻る") }
                Button(onClick = { /* preview: no-op */ }) { Text("編集") }
                Button(onClick = { /* preview: no-op */ }) { Text("削除") }
            }
        }
    }
}
package com.garagenote_android.features.fuel.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.garagenote_android.features.fuel.domain.FuelLogInput
import com.garagenote_android.shared.domain.FuelType
import com.garagenote_android.ui.theme.GarageNoteAndroidTheme
import java.time.LocalDate

@Composable
fun FuelLogCreateScreen(viewModelFactory: ViewModelProvider.Factory, navController: NavController) {
    val viewModel: FuelLogViewModel = viewModel(factory = viewModelFactory)
    val date = remember { mutableStateOf(LocalDate.now().toString()) }
    val mileage = remember { mutableStateOf("") }
    val amount = remember { mutableStateOf("") }
    val cost = remember { mutableStateOf("") }
    var fuelType by remember { mutableStateOf(FuelType.REGULAR) }
    val error = remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "給油記録 追加")
        OutlinedTextField(value = date.value, onValueChange = { date.value = it }, label = { Text("日付 (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = mileage.value, onValueChange = { mileage.value = it }, label = { Text("走行距離") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = amount.value, onValueChange = { amount.value = it }, label = { Text("給油量(L)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = cost.value, onValueChange = { cost.value = it }, label = { Text("金額") }, modifier = Modifier.fillMaxWidth())
        Text(text = "燃料種別")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FuelType.values().forEach { type ->
                FilterChip(
                    selected = fuelType == type,
                    onClick = { fuelType = type },
                    label = { Text(fuelTypeLabel(type)) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = fuelTypeColor(type),
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        if (error.value != null) {
            Text(text = error.value!!)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { navController.popBackStack() }) {
                Text("キャンセル")
            }
            Button(onClick = {
                val parsedDate = runCatching { LocalDate.parse(date.value) }.getOrNull()
                val parsedMileage = mileage.value.toIntOrNull()
                val parsedAmount = amount.value.toDoubleOrNull()
                val parsedCost = cost.value.toIntOrNull()
                if (parsedDate == null || parsedMileage == null || parsedAmount == null || parsedCost == null) {
                    error.value = "入力を確認してください"
                    return@Button
                }
                viewModel.add(
                    FuelLogInput(
                        date = parsedDate,
                        mileage = parsedMileage,
                        fuelAmount = parsedAmount,
                        fuelCost = parsedCost,
                        fuelType = fuelType
                    )
                )
                navController.popBackStack()
            }) {
                Text("保存")
            }
        }
    }
}

private fun fuelTypeLabel(type: FuelType): String =
    when (type) {
        FuelType.REGULAR -> "⛽ レギュラー"
        FuelType.PREMIUM -> "⛽ ハイオク"
        FuelType.DIESEL -> "⛽ 軽油"
    }

@Composable
private fun fuelTypeColor(type: FuelType) = when (type) {
    FuelType.REGULAR -> MaterialTheme.colorScheme.primary
    FuelType.PREMIUM -> MaterialTheme.colorScheme.secondary
    FuelType.DIESEL -> MaterialTheme.colorScheme.tertiary
}

@Preview(showBackground = true, name = "FuelLogCreate Preview")
@Composable
fun FuelLogCreateScreenPreview() {
    GarageNoteAndroidTheme {
        // preview 用に状態をローカルで用意（ViewModel / NavController は不要）
        val date = remember { mutableStateOf(LocalDate.now().toString()) }
        val mileage = remember { mutableStateOf("12345") }
        val amount = remember { mutableStateOf("45.6") }
        val cost = remember { mutableStateOf("6000") }
        var fuelType by remember { mutableStateOf(FuelType.REGULAR) }
        val error = remember { mutableStateOf<String?>(null) }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "給油記録 追加")
            OutlinedTextField(
                value = date.value,
                onValueChange = { date.value = it },
                label = { Text("日付 (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = mileage.value,
                onValueChange = { mileage.value = it },
                label = { Text("走行距離") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = amount.value,
                onValueChange = { amount.value = it },
                label = { Text("給油量(L)") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = cost.value,
                onValueChange = { cost.value = it },
                label = { Text("金額") },
                modifier = Modifier.fillMaxWidth()
            )
            Text(text = "燃料種別")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FuelType.values().forEach { type ->
                    FilterChip(
                        selected = fuelType == type,
                        onClick = { fuelType = type },
                        label = { Text(fuelTypeLabel(type)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = fuelTypeColor(type),
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }

            if (error.value != null) {
                Text(text = error.value!!)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { /* preview: no-op */ }) {
                    Text("キャンセル")
                }
                Button(onClick = { /* preview: no-op */ }) {
                    Text("保存")
                }
            }
        }
    }
}
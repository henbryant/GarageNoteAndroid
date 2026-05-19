package com.garagenote_android.features.maintenance.ui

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.garagenote_android.features.maintenance.domain.MaintenanceLogInput
import java.time.LocalDate

@Composable
fun MaintenanceLogCreateScreen(viewModelFactory: ViewModelProvider.Factory, navController: NavController) {
    val viewModel: MaintenanceLogViewModel = viewModel(factory = viewModelFactory)
    var maintenanceType by remember { mutableStateOf("") }
    val customType = remember { mutableStateOf("") }
    val date = remember { mutableStateOf(LocalDate.now().toString()) }
    val mileage = remember { mutableStateOf("") }
    val cost = remember { mutableStateOf("") }
    val memo = remember { mutableStateOf("") }
    val photoUri = remember { mutableStateOf("") }
    val error = remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "整備記録 追加")
        Text(text = "整備種別")
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            maintenanceTypeOptions().chunked(3).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    row.forEach { option ->
                        FilterChip(
                            selected = maintenanceType == option,
                            onClick = { maintenanceType = option },
                            label = { Text(option) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = maintenanceTypeColor(option),
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }
        }
        if (maintenanceType == OTHER_LABEL) {
            OutlinedTextField(
                value = customType.value,
                onValueChange = { customType.value = it },
                label = { Text("整備種別（自由入力）") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        OutlinedTextField(value = date.value, onValueChange = { date.value = it }, label = { Text("日付 (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = mileage.value, onValueChange = { mileage.value = it }, label = { Text("走行距離") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = cost.value, onValueChange = { cost.value = it }, label = { Text("金額") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = memo.value, onValueChange = { memo.value = it }, label = { Text("メモ") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = photoUri.value, onValueChange = { photoUri.value = it }, label = { Text("写真URI") }, modifier = Modifier.fillMaxWidth())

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
                val parsedCost = cost.value.toIntOrNull()
                val resolvedType = if (maintenanceType == OTHER_LABEL) customType.value else maintenanceType
                if (resolvedType.isBlank() || parsedDate == null || parsedMileage == null || parsedCost == null) {
                    error.value = "入力を確認してください"
                    return@Button
                }
                viewModel.add(
                    MaintenanceLogInput(
                        maintenanceType = resolvedType,
                        date = parsedDate,
                        mileage = parsedMileage,
                        cost = parsedCost,
                        memo = memo.value.ifBlank { null },
                        photoUri = photoUri.value.ifBlank { null }
                    )
                )
                navController.popBackStack()
            }) {
                Text("保存")
            }
        }
    }
}

private fun maintenanceTypeOptions(): List<String> = listOf(
    "🛢 オイル交換",
    "🛞 タイヤ交換",
    "🔧 点検",
    "✅ 車検整備",
    "🧾 自動車税",
    OTHER_LABEL
)

private const val OTHER_LABEL = "➕ その他"

@Composable
private fun maintenanceTypeColor(label: String) = when (normalizeOptionLabel(label)) {
    "オイル交換" -> MaterialTheme.colorScheme.primary
    "タイヤ交換" -> MaterialTheme.colorScheme.secondary
    "点検" -> MaterialTheme.colorScheme.tertiary
    "車検整備" -> MaterialTheme.colorScheme.primary
    "自動車税" -> MaterialTheme.colorScheme.error
    else -> MaterialTheme.colorScheme.primary
}

private fun normalizeOptionLabel(value: String): String =
    value.substringAfter(" ").ifBlank { value }

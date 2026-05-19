package com.garagenote_android.features.fuel.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.garagenote_android.features.fuel.domain.FuelLogInput
import com.garagenote_android.shared.domain.FuelType
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FuelLogEditScreen(
    viewModelFactory: ViewModelProvider.Factory,
    navController: NavController,
    id: String
) {
    val viewModel: FuelLogViewModel = viewModel(factory = viewModelFactory)
    val items = viewModel.items.collectAsState()
    val item = items.value.find { it.id == id }

    val date = remember { mutableStateOf("") }
    val mileage = remember { mutableStateOf("") }
    val amount = remember { mutableStateOf("") }
    val cost = remember { mutableStateOf("") }
    var fuelType by remember { mutableStateOf(FuelType.REGULAR) }
    val error = remember { mutableStateOf<String?>(null) }
    val showDiscardDialog = remember { mutableStateOf(false) }
    val initialDate = remember { mutableStateOf("") }
    val initialMileage = remember { mutableStateOf("") }
    val initialAmount = remember { mutableStateOf("") }
    val initialCost = remember { mutableStateOf("") }
    var initialFuelType by remember { mutableStateOf(FuelType.REGULAR) }

    LaunchedEffect(Unit) {
        if (items.value.isEmpty()) {
            viewModel.load()
        }
    }

    LaunchedEffect(item) {
        if (item != null) {
            date.value = item.date.toString()
            mileage.value = item.mileage.toString()
            amount.value = item.fuelAmount.toString()
            cost.value = item.fuelCost.toString()
            fuelType = item.fuelType
            initialDate.value = date.value
            initialMileage.value = mileage.value
            initialAmount.value = amount.value
            initialCost.value = cost.value
            initialFuelType = fuelType
        }
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "給油記録 編集")
        OutlinedTextField(value = date.value, onValueChange = { date.value = it }, label = { Text("日付 (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = mileage.value, onValueChange = { mileage.value = it }, label = { Text("走行距離") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = amount.value, onValueChange = { amount.value = it }, label = { Text("給油量(L)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = cost.value, onValueChange = { cost.value = it }, label = { Text("金額") }, modifier = Modifier.fillMaxWidth())
        Text(text = "燃料種別")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FuelType.entries.forEach { type ->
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
            Button(onClick = {
                val dirty = date.value != initialDate.value ||
                    mileage.value != initialMileage.value ||
                    amount.value != initialAmount.value ||
                    cost.value != initialCost.value ||
                    fuelType != initialFuelType
                if (dirty) {
                    showDiscardDialog.value = true
                } else {
                    navController.popBackStack()
                }
            }) {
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
                viewModel.update(
                    id,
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

    if (showDiscardDialog.value) {
        AlertDialog(
            onDismissRequest = { showDiscardDialog.value = false },
            confirmButton = {
                Button(onClick = {
                    showDiscardDialog.value = false
                    navController.popBackStack()
                }) { Text("破棄") }
            },
            dismissButton = {
                Button(onClick = { showDiscardDialog.value = false }) { Text("続ける") }
            },
            title = { Text("変更を破棄しますか？") },
            text = { Text("編集内容は保存されません。") }
        )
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

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true, name = "FuelLogEdit Preview")
@Composable
fun FuelLogEditScreenPreview() {
    // フル修飾でテーマを呼び出すので import は不要
    com.garagenote_android.ui.theme.GarageNoteAndroidTheme {
        // プレビュー用に ViewModel / NavController を使わずローカル状態で再現
        val date = remember { mutableStateOf("2026-05-19") }
        val mileage = remember { mutableStateOf("12345") }
        val amount = remember { mutableStateOf("45.6") }
        val cost = remember { mutableStateOf("6000") }
        var fuelType by remember { mutableStateOf(FuelType.REGULAR) }
        val error = remember { mutableStateOf<String?>(null) }
        val showDiscardDialog = remember { mutableStateOf(false) }
        val initialDate = remember { mutableStateOf(date.value) }
        val initialMileage = remember { mutableStateOf(mileage.value) }
        val initialAmount = remember { mutableStateOf(amount.value) }
        val initialCost = remember { mutableStateOf(cost.value) }
        var initialFuelType by remember { mutableStateOf(fuelType) }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "給油記録 編集")
            OutlinedTextField(value = date.value, onValueChange = { date.value = it }, label = { Text("日付 (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = mileage.value, onValueChange = { mileage.value = it }, label = { Text("走行距離") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = amount.value, onValueChange = { amount.value = it }, label = { Text("給油量(L)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = cost.value, onValueChange = { cost.value = it }, label = { Text("金額") }, modifier = Modifier.fillMaxWidth())
            Text(text = "燃料種別")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // ファイル本体では FuelType.entries を使用しているので合わせる
                FuelType.entries.forEach { type ->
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
                Button(onClick = {
                    val dirty = date.value != initialDate.value ||
                        mileage.value != initialMileage.value ||
                        amount.value != initialAmount.value ||
                        cost.value != initialCost.value ||
                        fuelType != initialFuelType
                    if (dirty) {
                        showDiscardDialog.value = true
                    } else {
                        /* preview: no-op */
                    }
                }) {
                    Text("キャンセル")
                }
                Button(onClick = {
                    // プレビューでは保存処理は実行しない
                }) {
                    Text("保存")
                }
            }
        }

        if (showDiscardDialog.value) {
            AlertDialog(
                onDismissRequest = { showDiscardDialog.value = false },
                confirmButton = {
                    Button(onClick = { showDiscardDialog.value = false }) { Text("破棄") }
                },
                dismissButton = {
                    Button(onClick = { showDiscardDialog.value = false }) { Text("続ける") }
                },
                title = { Text("変更を破棄しますか？") },
                text = { Text("編集内容は保存されません。") }
            )
        }
    }
}
package com.garagenote_android.features.maintenance.ui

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

@Composable
fun MaintenanceLogDetailScreen(
    viewModelFactory: ViewModelProvider.Factory,
    navController: NavController,
    id: String
) {
    val viewModel: MaintenanceLogViewModel = viewModel(factory = viewModelFactory)
    val items = viewModel.items.collectAsState()
    val item = items.value.find { it.id == id }

    LaunchedEffect(Unit) {
        if (items.value.isEmpty()) {
            viewModel.load()
        }
    }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "整備詳細")
        if (item == null) {
            Text(text = "データが見つかりません")
        } else {
            Text(text = "日付: ${item.date}")
            Text(text = "整備種別: ${item.maintenanceType}")
            Text(text = "走行距離: ${item.mileage} km")
            Text(text = "金額: ¥${item.cost}")
            Text(text = "メモ: ${item.memo ?: "-"}")
            Text(text = "写真URI: ${item.photoUri ?: "-"}")
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { navController.popBackStack() }) { Text("戻る") }
            Button(onClick = { navController.navigate(Routes.MaintenanceEdit.createRoute(id)) }) { Text("編集") }
            Button(onClick = {
                if (item != null) {
                    viewModel.delete(id)
                }
                navController.popBackStack()
            }) { Text("削除") }
        }
    }
}

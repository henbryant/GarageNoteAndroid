package com.garagenote_android.features.expiration.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.garagenote_android.shared.domain.ExpirationType
import com.garagenote_android.shared.domain.displayName
import java.time.LocalDate

@Composable
fun ExpirationEditScreen(
    viewModelFactory: ViewModelProvider.Factory,
    navController: NavController,
    type: String
) {
    val viewModel: ExpirationViewModel = viewModel(factory = viewModelFactory)
    val items = viewModel.items.collectAsState()
    val targetType = runCatching { ExpirationType.valueOf(type) }.getOrNull()
    val date = remember { mutableStateOf(LocalDate.now().toString()) }
    val error = remember { mutableStateOf<String?>(null) }
    val showDiscardDialog = remember { mutableStateOf(false) }
    val initialDate = remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.load()
    }

    LaunchedEffect(items.value) {
        val item = items.value.find { it.type.name == type }
        if (item != null) {
            date.value = item.expirationDate.toString()
            initialDate.value = date.value
        }
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "期限編集: ${targetType?.displayName() ?: type}")
        OutlinedTextField(
            value = date.value,
            onValueChange = { date.value = it },
            label = { Text("期限日 (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )
        if (error.value != null) {
            Text(text = error.value!!)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                val dirty = date.value != initialDate.value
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
                if (parsedDate == null || targetType == null) {
                    error.value = "入力を確認してください"
                    return@Button
                }
                viewModel.upsert(targetType, parsedDate, notificationsEnabled = true)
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

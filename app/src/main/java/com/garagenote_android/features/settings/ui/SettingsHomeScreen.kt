package com.garagenote_android.features.settings.ui

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SettingsHomeScreen(viewModelFactory: ViewModelProvider.Factory) {
    val viewModel: SettingsViewModel = viewModel(factory = viewModelFactory)
    val enabled = viewModel.notificationsEnabled.collectAsState()
    val fuelUnitIsKmPerLiter = viewModel.fuelUnitIsKmPerLiter.collectAsState()
    val context = LocalContext.current
    val pendingToggle = remember { mutableStateOf<Boolean?>(null) }
    val showResetDialog = remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        val target = pendingToggle.value
        if (target == true && granted) {
            viewModel.setNotificationsEnabled(true)
        } else if (target == true && !granted) {
            viewModel.setNotificationsEnabled(false)
        }
        pendingToggle.value = null
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "設定")
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(text = "通知")
            Switch(
                checked = enabled.value,
                onCheckedChange = { checked ->
                    if (Build.VERSION.SDK_INT >= 33) {
                        val permission = Manifest.permission.POST_NOTIFICATIONS
                        val granted = ContextCompat.checkSelfPermission(context, permission) == android.content.pm.PackageManager.PERMISSION_GRANTED
                        if (checked && !granted) {
                            pendingToggle.value = true
                            launcher.launch(permission)
                        } else {
                            viewModel.setNotificationsEnabled(checked)
                        }
                    } else {
                        viewModel.setNotificationsEnabled(checked)
                    }
                }
            )
        }

        if (!enabled.value) {
            Card(
                colors = CardDefaults.cardColors(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "通知がオフです")
                    Text(text = "期限リマインドは届きません。")
                }
            }
        }

        Column(modifier = Modifier.fillMaxWidth()) {
            Text(text = "燃費単位")
            Switch(
                checked = fuelUnitIsKmPerLiter.value,
                onCheckedChange = { checked ->
                    viewModel.setFuelUnitIsKmPerLiter(checked)
                }
            )
            Text(text = if (fuelUnitIsKmPerLiter.value) "km/L" else "L/100km")
        }

        Button(onClick = { showResetDialog.value = true }) {
            Text(text = "データ初期化")
        }
    }

    if (showResetDialog.value) {
        AlertDialog(
            onDismissRequest = { showResetDialog.value = false },
            confirmButton = {
                Button(onClick = {
                    viewModel.clearAll()
                    showResetDialog.value = false
                }) { Text("初期化") }
            },
            dismissButton = {
                Button(onClick = { showResetDialog.value = false }) { Text("キャンセル") }
            },
            title = { Text("初期化確認") },
            text = { Text("設定を初期化します。記録データは削除されません。") }
        )
    }
}

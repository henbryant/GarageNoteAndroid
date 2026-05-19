package com.garagenote_android.features.expiration.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.garagenote_android.shared.domain.ExpirationType
import com.garagenote_android.shared.domain.displayName

@Composable
fun ExpirationHomeScreen(viewModelFactory: ViewModelProvider.Factory, navController: NavController) {
    val viewModel: ExpirationViewModel = viewModel(factory = viewModelFactory)
    val items = viewModel.items.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.load()
    }

    val types = listOf(
        ExpirationType.VEHICLE_INSPECTION,
        ExpirationType.INSURANCE,
        ExpirationType.TIRE_REPLACEMENT
    )

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "期限管理", style = MaterialTheme.typography.titleMedium)
        types.forEach { type ->
            val item = items.value.find { it.type == type }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(Routes.ExpirationEdit.createRoute(type.name)) }
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = type.displayName())
                Text(text = item?.expirationDate?.toString() ?: "未設定")
            }
            HorizontalDivider()
        }
    }
}

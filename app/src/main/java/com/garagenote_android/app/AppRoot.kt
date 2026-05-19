package com.garagenote_android.app

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavType
import androidx.lifecycle.ViewModelProvider
import com.garagenote_android.features.analytics.ui.MonthlyAnalyticsScreen
import com.garagenote_android.features.expiration.ui.ExpirationHomeScreen
import com.garagenote_android.features.expiration.ui.ExpirationEditScreen
import com.garagenote_android.features.logs.ui.LogsHomeScreen
import com.garagenote_android.features.fuel.ui.FuelLogCreateScreen
import com.garagenote_android.features.fuel.ui.FuelLogDetailScreen
import com.garagenote_android.features.fuel.ui.FuelLogEditScreen
import com.garagenote_android.features.maintenance.ui.MaintenanceLogCreateScreen
import com.garagenote_android.features.maintenance.ui.MaintenanceLogDetailScreen
import com.garagenote_android.features.maintenance.ui.MaintenanceLogEditScreen
import com.garagenote_android.features.settings.ui.SettingsHomeScreen

@Composable
fun AppRoot(viewModelFactory: ViewModelProvider.Factory) {
    val navController = rememberNavController()
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route

    val tabs = listOf(
        TabItem(
            route = Routes.Logs.route,
            label = "記録",
            icon = Icons.AutoMirrored.Filled.List
        ),
        TabItem(
            route = Routes.Expiration.route,
            label = "期限",
            icon = Icons.Default.Notifications
        ),
        TabItem(
            route = Routes.Analytics.route,
            label = "分析",
            icon = Icons.Default.Analytics
        ),
        TabItem(
            route = Routes.Settings.route,
            label = "設定",
            icon = Icons.Default.Settings
        )
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            if (currentRoute != tab.route) {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { androidx.compose.material3.Text(tab.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Logs.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.Logs.route) { LogsHomeScreen(viewModelFactory, navController) }
            composable(Routes.Expiration.route) { ExpirationHomeScreen(viewModelFactory, navController) }
            composable(Routes.Analytics.route) { MonthlyAnalyticsScreen(viewModelFactory) }
            composable(Routes.Settings.route) { SettingsHomeScreen(viewModelFactory) }

            composable(Routes.FuelCreate.route) { FuelLogCreateScreen(viewModelFactory, navController) }
            composable(
                Routes.FuelDetail.route,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                FuelLogDetailScreen(
                    viewModelFactory,
                    navController,
                    backStackEntry.arguments?.getString("id").orEmpty()
                )
            }
            composable(
                Routes.FuelEdit.route,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                FuelLogEditScreen(
                    viewModelFactory,
                    navController,
                    backStackEntry.arguments?.getString("id").orEmpty()
                )
            }

            composable(Routes.MaintenanceCreate.route) { MaintenanceLogCreateScreen(viewModelFactory, navController) }
            composable(
                Routes.MaintenanceDetail.route,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                MaintenanceLogDetailScreen(
                    viewModelFactory,
                    navController,
                    backStackEntry.arguments?.getString("id").orEmpty()
                )
            }
            composable(
                Routes.MaintenanceEdit.route,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                MaintenanceLogEditScreen(
                    viewModelFactory,
                    navController,
                    backStackEntry.arguments?.getString("id").orEmpty()
                )
            }

            composable(
                Routes.ExpirationEdit.route,
                arguments = listOf(navArgument("type") { type = NavType.StringType })
            ) { backStackEntry ->
                ExpirationEditScreen(
                    viewModelFactory,
                    navController,
                    backStackEntry.arguments?.getString("type").orEmpty()
                )
            }
        }
    }
}

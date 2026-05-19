package com.garagenote_android.app

sealed class Routes(val route: String) {
    data object Logs : Routes("logs")
    data object Expiration : Routes("expiration")
    data object Analytics : Routes("analytics")
    data object Settings : Routes("settings")

    data object FuelCreate : Routes("fuel/create")
    data object FuelDetail : Routes("fuel/detail/{id}") {
        fun createRoute(id: String) = "fuel/detail/$id"
    }
    data object FuelEdit : Routes("fuel/edit/{id}") {
        fun createRoute(id: String) = "fuel/edit/$id"
    }

    data object MaintenanceCreate : Routes("maintenance/create")
    data object MaintenanceDetail : Routes("maintenance/detail/{id}") {
        fun createRoute(id: String) = "maintenance/detail/$id"
    }
    data object MaintenanceEdit : Routes("maintenance/edit/{id}") {
        fun createRoute(id: String) = "maintenance/edit/$id"
    }

    data object ExpirationEdit : Routes("expiration/edit/{type}") {
        fun createRoute(type: String) = "expiration/edit/$type"
    }
}

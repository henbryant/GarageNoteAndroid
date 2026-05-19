package com.garagenote_android.app.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.garagenote_android.features.analytics.ui.AnalyticsViewModel
import com.garagenote_android.features.expiration.ui.ExpirationViewModel
import com.garagenote_android.features.fuel.ui.FuelLogViewModel
import com.garagenote_android.features.maintenance.ui.MaintenanceLogViewModel
import com.garagenote_android.features.settings.ui.SettingsViewModel

class AppViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(FuelLogViewModel::class.java) ->
                FuelLogViewModel(container.fuelLogUseCase) as T
            modelClass.isAssignableFrom(MaintenanceLogViewModel::class.java) ->
                MaintenanceLogViewModel(container.maintenanceLogUseCase) as T
            modelClass.isAssignableFrom(ExpirationViewModel::class.java) ->
                ExpirationViewModel(container.expirationUseCase, container.notificationScheduler, container.settingsUseCase) as T
            modelClass.isAssignableFrom(AnalyticsViewModel::class.java) ->
                AnalyticsViewModel(container.analyticsUseCase) as T
            modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
                SettingsViewModel(container.settingsUseCase) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}

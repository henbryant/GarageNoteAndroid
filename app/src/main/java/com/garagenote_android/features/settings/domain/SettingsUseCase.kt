package com.garagenote_android.features.settings.domain

import com.garagenote_android.features.settings.data.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsUseCase(
    private val repository: SettingsRepository
) {
    val notificationsEnabled: Flow<Boolean> = repository.notificationsEnabled
    val fuelUnitIsKmPerLiter: Flow<Boolean> = repository.fuelUnitIsKmPerLiter

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        repository.setNotificationsEnabled(enabled)
    }

    suspend fun setFuelUnitIsKmPerLiter(enabled: Boolean) {
        repository.setFuelUnitIsKmPerLiter(enabled)
    }

    suspend fun clearAll() {
        repository.clearAll()
    }
}

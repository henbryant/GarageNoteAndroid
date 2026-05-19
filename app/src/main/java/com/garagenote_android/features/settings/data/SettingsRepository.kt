package com.garagenote_android.features.settings.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsRepository(
    private val context: Context
) {
    private val notificationsEnabledKey = booleanPreferencesKey("notifications_enabled")
    private val fuelUnitIsKmPerLiterKey = booleanPreferencesKey("fuel_unit_km_per_liter")

    val notificationsEnabled: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[notificationsEnabledKey] ?: false
    }

    val fuelUnitIsKmPerLiter: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[fuelUnitIsKmPerLiterKey] ?: true
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[notificationsEnabledKey] = enabled
        }
    }

    suspend fun setFuelUnitIsKmPerLiter(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[fuelUnitIsKmPerLiterKey] = enabled
        }
    }

    suspend fun clearAll() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }
}

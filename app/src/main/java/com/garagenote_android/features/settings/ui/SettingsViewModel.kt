package com.garagenote_android.features.settings.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.garagenote_android.features.settings.domain.SettingsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val useCase: SettingsUseCase
) : ViewModel() {
    private val _notificationsEnabled = MutableStateFlow(false)
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()
    private val _fuelUnitIsKmPerLiter = MutableStateFlow(true)
    val fuelUnitIsKmPerLiter: StateFlow<Boolean> = _fuelUnitIsKmPerLiter.asStateFlow()

    init {
        viewModelScope.launch {
            useCase.notificationsEnabled.collectLatest { enabled ->
                _notificationsEnabled.value = enabled
            }
        }
        viewModelScope.launch {
            useCase.fuelUnitIsKmPerLiter.collectLatest { enabled ->
                _fuelUnitIsKmPerLiter.value = enabled
            }
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            useCase.setNotificationsEnabled(enabled)
        }
    }

    fun setFuelUnitIsKmPerLiter(enabled: Boolean) {
        viewModelScope.launch {
            useCase.setFuelUnitIsKmPerLiter(enabled)
        }
    }

    fun clearAll() {
        viewModelScope.launch {
            useCase.clearAll()
        }
    }
}

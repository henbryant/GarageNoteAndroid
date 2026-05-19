package com.garagenote_android.features.expiration.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.garagenote_android.features.expiration.domain.usecase.ExpirationUseCase
import com.garagenote_android.features.settings.domain.SettingsUseCase
import com.garagenote_android.infrastructure.notifications.NotificationScheduler
import com.garagenote_android.shared.domain.ExpirationItem
import com.garagenote_android.shared.domain.ExpirationType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDate

class ExpirationViewModel(
    private val useCase: ExpirationUseCase,
    private val scheduler: NotificationScheduler,
    private val settingsUseCase: SettingsUseCase
) : ViewModel() {
    private val _items = MutableStateFlow<List<ExpirationItem>>(emptyList())
    val items: StateFlow<List<ExpirationItem>> = _items.asStateFlow()

    fun load() {
        viewModelScope.launch {
            _items.value = useCase.list()
        }
    }

    fun upsert(type: ExpirationType, date: LocalDate, notificationsEnabled: Boolean = true) {
        viewModelScope.launch {
            val enabled = notificationsEnabled && settingsUseCase.notificationsEnabled.first()
            val item = useCase.upsert(type, date, enabled)
            _items.value = useCase.list()
            if (enabled) {
                scheduler.scheduleReminder(item)
            } else {
                scheduler.cancelReminder(type.name)
            }
        }
    }
}

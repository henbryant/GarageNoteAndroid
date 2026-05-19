package com.garagenote_android.features.maintenance.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.garagenote_android.features.maintenance.domain.MaintenanceLogInput
import com.garagenote_android.features.maintenance.domain.usecase.MaintenanceLogUseCase
import com.garagenote_android.shared.domain.MaintenanceLog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MaintenanceLogViewModel(
    private val useCase: MaintenanceLogUseCase
) : ViewModel() {
    private val _items = MutableStateFlow<List<MaintenanceLog>>(emptyList())
    val items: StateFlow<List<MaintenanceLog>> = _items.asStateFlow()

    fun load() {
        viewModelScope.launch {
            _items.value = useCase.list()
        }
    }

    fun add(input: MaintenanceLogInput) {
        viewModelScope.launch {
            useCase.create(input)
            _items.value = useCase.list()
        }
    }

    fun update(id: String, input: MaintenanceLogInput) {
        viewModelScope.launch {
            useCase.update(id, input)
            _items.value = useCase.list()
        }
    }

    fun delete(id: String) {
        viewModelScope.launch {
            useCase.remove(id)
            _items.value = useCase.list()
        }
    }
}

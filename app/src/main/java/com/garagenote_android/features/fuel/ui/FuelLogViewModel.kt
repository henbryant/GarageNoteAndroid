package com.garagenote_android.features.fuel.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.garagenote_android.features.fuel.domain.FuelLogInput
import com.garagenote_android.features.fuel.domain.usecase.FuelLogUseCase
import com.garagenote_android.shared.domain.FuelLog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FuelLogViewModel(
    private val useCase: FuelLogUseCase
) : ViewModel() {
    private val _items = MutableStateFlow<List<FuelLog>>(emptyList())
    val items: StateFlow<List<FuelLog>> = _items.asStateFlow()

    fun load() {
        viewModelScope.launch {
            _items.value = useCase.list()
        }
    }

    fun add(input: FuelLogInput) {
        viewModelScope.launch {
            useCase.create(input)
            _items.value = useCase.list()
        }
    }

    fun update(id: String, input: FuelLogInput) {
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

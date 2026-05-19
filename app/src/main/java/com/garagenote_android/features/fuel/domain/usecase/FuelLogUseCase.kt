package com.garagenote_android.features.fuel.domain.usecase

import com.garagenote_android.features.fuel.domain.FuelLogInput
import com.garagenote_android.features.fuel.domain.FuelRepository
import com.garagenote_android.shared.domain.FuelLog

class FuelLogUseCase(
    private val repository: FuelRepository
) {
    suspend fun list(): List<FuelLog> = repository.list()

    suspend fun get(id: String): FuelLog? = repository.get(id)

    suspend fun create(input: FuelLogInput): FuelLog = repository.create(input)

    suspend fun update(id: String, input: FuelLogInput): FuelLog = repository.update(id, input)

    suspend fun remove(id: String) = repository.remove(id)
}

package com.garagenote_android.features.maintenance.domain.usecase

import com.garagenote_android.features.maintenance.domain.MaintenanceLogInput
import com.garagenote_android.features.maintenance.domain.MaintenanceRepository
import com.garagenote_android.shared.domain.MaintenanceLog

class MaintenanceLogUseCase(
    private val repository: MaintenanceRepository
) {
    suspend fun list(): List<MaintenanceLog> = repository.list()

    suspend fun get(id: String): MaintenanceLog? = repository.get(id)

    suspend fun create(input: MaintenanceLogInput): MaintenanceLog = repository.create(input)

    suspend fun update(id: String, input: MaintenanceLogInput): MaintenanceLog = repository.update(id, input)

    suspend fun remove(id: String) = repository.remove(id)
}

package com.garagenote_android.features.maintenance.domain

import com.garagenote_android.shared.domain.MaintenanceLog

interface MaintenanceRepository {
    suspend fun list(): List<MaintenanceLog>
    suspend fun get(id: String): MaintenanceLog?
    suspend fun create(input: MaintenanceLogInput): MaintenanceLog
    suspend fun update(id: String, input: MaintenanceLogInput): MaintenanceLog
    suspend fun remove(id: String)
}

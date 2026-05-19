package com.garagenote_android.features.maintenance.data

import com.garagenote_android.features.maintenance.domain.MaintenanceLogInput
import com.garagenote_android.features.maintenance.domain.MaintenanceRepository
import com.garagenote_android.infrastructure.db.dao.MaintenanceLogDao
import com.garagenote_android.infrastructure.db.entity.MaintenanceLogEntity
import com.garagenote_android.shared.domain.MaintenanceLog
import java.time.LocalDateTime
import java.util.UUID

class MaintenanceRepositoryImpl(
    private val dao: MaintenanceLogDao
) : MaintenanceRepository {
    override suspend fun list(): List<MaintenanceLog> =
        dao.list().map { it.toDomain() }

    override suspend fun get(id: String): MaintenanceLog? =
        dao.get(id)?.toDomain()

    override suspend fun create(input: MaintenanceLogInput): MaintenanceLog {
        val entity = MaintenanceLogEntity(
            id = UUID.randomUUID().toString(),
            maintenanceType = input.maintenanceType,
            date = input.date,
            mileage = input.mileage,
            cost = input.cost,
            memo = input.memo,
            photoUri = input.photoUri,
            createdAt = LocalDateTime.now()
        )
        dao.insert(entity)
        return entity.toDomain()
    }

    override suspend fun update(id: String, input: MaintenanceLogInput): MaintenanceLog {
        val existing = dao.get(id) ?: return create(input)
        val entity = existing.copy(
            maintenanceType = input.maintenanceType,
            date = input.date,
            mileage = input.mileage,
            cost = input.cost,
            memo = input.memo,
            photoUri = input.photoUri
        )
        dao.update(entity)
        return entity.toDomain()
    }

    override suspend fun remove(id: String) {
        val existing = dao.get(id) ?: return
        dao.delete(existing)
    }
}

package com.garagenote_android.features.expiration.data

import com.garagenote_android.features.expiration.domain.ExpirationRepository
import com.garagenote_android.infrastructure.db.dao.ExpirationItemDao
import com.garagenote_android.infrastructure.db.entity.ExpirationItemEntity
import com.garagenote_android.shared.domain.ExpirationItem
import com.garagenote_android.shared.domain.ExpirationType
import java.time.LocalDate
import com.garagenote_android.features.expiration.domain.usecase.CalculateReminderDateUseCase
import java.time.LocalDateTime
import java.util.UUID

class ExpirationRepositoryImpl(
    private val dao: ExpirationItemDao,
    private val calculateReminderDateUseCase: CalculateReminderDateUseCase = CalculateReminderDateUseCase()
) : ExpirationRepository {
    override suspend fun list(): List<ExpirationItem> =
        dao.list().map { it.toDomain() }

    override suspend fun getByType(type: ExpirationType): ExpirationItem? =
        dao.getByType(type.name)?.toDomain()

    override suspend fun upsert(
        type: ExpirationType,
        date: LocalDate,
        notificationsEnabled: Boolean
    ): ExpirationItem {
        val reminderDate = calculateReminderDateUseCase.invoke(date)
        val existing = dao.getByType(type.name)
        val entity = if (existing == null) {
            ExpirationItemEntity(
                id = UUID.randomUUID().toString(),
                type = type.name,
                expirationDate = date,
                reminderDate = reminderDate,
                createdAt = LocalDateTime.now()
            )
        } else {
            existing.copy(
                expirationDate = date,
                reminderDate = reminderDate
            )
        }
        dao.upsert(entity)
        return entity.toDomain()
    }
}

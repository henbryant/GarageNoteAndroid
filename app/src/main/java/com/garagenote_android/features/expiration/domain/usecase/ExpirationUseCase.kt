package com.garagenote_android.features.expiration.domain.usecase

import com.garagenote_android.features.expiration.domain.ExpirationRepository
import com.garagenote_android.shared.domain.ExpirationItem
import com.garagenote_android.shared.domain.ExpirationType
import java.time.LocalDate

class ExpirationUseCase(
    private val repository: ExpirationRepository
) {
    suspend fun list(): List<ExpirationItem> = repository.list()

    suspend fun getByType(type: ExpirationType): ExpirationItem? = repository.getByType(type)

    suspend fun upsert(type: ExpirationType, date: LocalDate, notificationsEnabled: Boolean = true): ExpirationItem =
        repository.upsert(type, date, notificationsEnabled)
}

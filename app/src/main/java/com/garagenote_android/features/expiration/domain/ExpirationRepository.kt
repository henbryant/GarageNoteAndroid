package com.garagenote_android.features.expiration.domain

import com.garagenote_android.shared.domain.ExpirationItem
import com.garagenote_android.shared.domain.ExpirationType
import java.time.LocalDate

interface ExpirationRepository {
    suspend fun list(): List<ExpirationItem>
    suspend fun getByType(type: ExpirationType): ExpirationItem?
    suspend fun upsert(type: ExpirationType, date: LocalDate, notificationsEnabled: Boolean = true): ExpirationItem
}

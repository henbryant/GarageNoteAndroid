package com.garagenote_android.features.expiration.data

import com.garagenote_android.infrastructure.db.entity.ExpirationItemEntity
import com.garagenote_android.shared.domain.ExpirationItem
import com.garagenote_android.shared.domain.ExpirationType

fun ExpirationItemEntity.toDomain(): ExpirationItem =
    ExpirationItem(
        id = id,
        type = ExpirationType.valueOf(type),
        expirationDate = expirationDate,
        reminderDate = reminderDate,
        createdAt = createdAt
    )

package com.garagenote_android.shared.domain

import java.time.LocalDate
import java.time.LocalDateTime

data class ExpirationItem(
    val id: String,
    val type: ExpirationType,
    val expirationDate: LocalDate,
    val reminderDate: LocalDate,
    val createdAt: LocalDateTime
)

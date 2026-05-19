package com.garagenote_android.features.expiration.domain.usecase

import java.time.LocalDate

class CalculateReminderDateUseCase {
    fun invoke(expirationDate: LocalDate): LocalDate = expirationDate.minusDays(30)
}

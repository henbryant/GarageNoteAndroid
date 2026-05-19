package com.garagenote_android.shared.domain

import java.time.LocalDateTime

data class Vehicle(
    val id: String,
    val name: String?,
    val createdAt: LocalDateTime
)

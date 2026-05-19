package com.garagenote_android.features.fuel.domain

import com.garagenote_android.shared.domain.FuelLog

interface FuelRepository {
    suspend fun list(): List<FuelLog>
    suspend fun get(id: String): FuelLog?
    suspend fun create(input: FuelLogInput): FuelLog
    suspend fun update(id: String, input: FuelLogInput): FuelLog
    suspend fun remove(id: String)
}

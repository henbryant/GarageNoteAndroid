package com.garagenote_android.features.fuel.data

import com.garagenote_android.features.fuel.domain.FuelLogInput
import com.garagenote_android.features.fuel.domain.FuelRepository
import com.garagenote_android.infrastructure.db.dao.FuelLogDao
import com.garagenote_android.infrastructure.db.entity.FuelLogEntity
import com.garagenote_android.shared.domain.FuelLog
import java.time.LocalDateTime
import java.util.UUID

class FuelRepositoryImpl(
    private val dao: FuelLogDao
) : FuelRepository {
    override suspend fun list(): List<FuelLog> =
        dao.list().map { it.toDomain() }

    override suspend fun get(id: String): FuelLog? =
        dao.get(id)?.toDomain()

    override suspend fun create(input: FuelLogInput): FuelLog {
        val efficiency = calculateEfficiency(input.mileage, input.fuelAmount)
        val entity = FuelLogEntity(
            id = UUID.randomUUID().toString(),
            date = input.date,
            mileage = input.mileage,
            fuelAmount = input.fuelAmount,
            fuelCost = input.fuelCost,
            fuelType = input.fuelType.name,
            fuelEfficiency = efficiency,
            createdAt = LocalDateTime.now()
        )
        dao.insert(entity)
        return entity.toDomain()
    }

    override suspend fun update(id: String, input: FuelLogInput): FuelLog {
        val existing = dao.get(id) ?: return create(input)
        val efficiency = calculateEfficiency(input.mileage, input.fuelAmount)
        val entity = existing.copy(
            date = input.date,
            mileage = input.mileage,
            fuelAmount = input.fuelAmount,
            fuelCost = input.fuelCost,
            fuelType = input.fuelType.name,
            fuelEfficiency = efficiency
        )
        dao.update(entity)
        return entity.toDomain()
    }

    override suspend fun remove(id: String) {
        val existing = dao.get(id) ?: return
        dao.delete(existing)
    }

    private fun calculateEfficiency(currentMileage: Int, fuelAmount: Double): Double? {
        if (fuelAmount <= 0.0) {
            return null
        }
        return currentMileage.toDouble() / fuelAmount
    }
}

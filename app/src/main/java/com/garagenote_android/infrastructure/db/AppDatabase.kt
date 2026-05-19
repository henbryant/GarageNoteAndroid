package com.garagenote_android.infrastructure.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.garagenote_android.infrastructure.db.dao.ExpirationItemDao
import com.garagenote_android.infrastructure.db.dao.FuelLogDao
import com.garagenote_android.infrastructure.db.dao.MaintenanceLogDao
import com.garagenote_android.infrastructure.db.dao.VehicleDao
import com.garagenote_android.infrastructure.db.entity.ExpirationItemEntity
import com.garagenote_android.infrastructure.db.entity.FuelLogEntity
import com.garagenote_android.infrastructure.db.entity.MaintenanceLogEntity
import com.garagenote_android.infrastructure.db.entity.VehicleEntity

@Database(
    entities = [
        VehicleEntity::class,
        FuelLogEntity::class,
        MaintenanceLogEntity::class,
        ExpirationItemEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vehicleDao(): VehicleDao
    abstract fun fuelLogDao(): FuelLogDao
    abstract fun maintenanceLogDao(): MaintenanceLogDao
    abstract fun expirationItemDao(): ExpirationItemDao
}

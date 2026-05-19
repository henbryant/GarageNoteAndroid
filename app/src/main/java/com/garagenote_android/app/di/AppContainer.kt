package com.garagenote_android.app.di

import android.content.Context
import androidx.room.Room
import com.garagenote_android.features.analytics.data.AnalyticsRepositoryImpl
import com.garagenote_android.features.analytics.domain.AnalyticsRepository
import com.garagenote_android.features.analytics.domain.usecase.AnalyticsUseCase
import com.garagenote_android.features.expiration.data.ExpirationRepositoryImpl
import com.garagenote_android.features.expiration.domain.ExpirationRepository
import com.garagenote_android.features.expiration.domain.usecase.ExpirationUseCase
import com.garagenote_android.features.fuel.data.FuelRepositoryImpl
import com.garagenote_android.features.fuel.domain.FuelRepository
import com.garagenote_android.features.fuel.domain.usecase.FuelLogUseCase
import com.garagenote_android.features.maintenance.data.MaintenanceRepositoryImpl
import com.garagenote_android.features.maintenance.domain.MaintenanceRepository
import com.garagenote_android.features.maintenance.domain.usecase.MaintenanceLogUseCase
import com.garagenote_android.features.settings.data.SettingsRepository
import com.garagenote_android.features.settings.domain.SettingsUseCase
import com.garagenote_android.infrastructure.db.AppDatabase
import com.garagenote_android.infrastructure.notifications.NotificationScheduler

interface AppContainer {
    val database: AppDatabase
    val fuelRepository: FuelRepository
    val maintenanceRepository: MaintenanceRepository
    val expirationRepository: ExpirationRepository
    val analyticsRepository: AnalyticsRepository
    val settingsRepository: SettingsRepository
    val settingsUseCase: SettingsUseCase
    val fuelLogUseCase: FuelLogUseCase
    val maintenanceLogUseCase: MaintenanceLogUseCase
    val expirationUseCase: ExpirationUseCase
    val analyticsUseCase: AnalyticsUseCase
    val notificationScheduler: NotificationScheduler
}

class DefaultAppContainer(
    private val context: Context
) : AppContainer {
    override val database: AppDatabase by lazy {
        Room.databaseBuilder(context, AppDatabase::class.java, "garagenote.db")
            .fallbackToDestructiveMigration(true)
            .build()
    }

    override val fuelRepository: FuelRepository by lazy {
        FuelRepositoryImpl(database.fuelLogDao())
    }

    override val maintenanceRepository: MaintenanceRepository by lazy {
        MaintenanceRepositoryImpl(database.maintenanceLogDao())
    }

    override val expirationRepository: ExpirationRepository by lazy {
        ExpirationRepositoryImpl(database.expirationItemDao())
    }

    override val analyticsRepository: AnalyticsRepository by lazy {
        AnalyticsRepositoryImpl(database.fuelLogDao(), database.maintenanceLogDao())
    }

    override val settingsRepository: SettingsRepository by lazy {
        SettingsRepository(context)
    }

    override val settingsUseCase: SettingsUseCase by lazy {
        SettingsUseCase(settingsRepository)
    }

    override val notificationScheduler: NotificationScheduler by lazy {
        NotificationScheduler(context)
    }

    override val fuelLogUseCase: FuelLogUseCase by lazy {
        FuelLogUseCase(fuelRepository)
    }

    override val maintenanceLogUseCase: MaintenanceLogUseCase by lazy {
        MaintenanceLogUseCase(maintenanceRepository)
    }

    override val expirationUseCase: ExpirationUseCase by lazy {
        ExpirationUseCase(expirationRepository)
    }

    override val analyticsUseCase: AnalyticsUseCase by lazy {
        AnalyticsUseCase(analyticsRepository)
    }
}

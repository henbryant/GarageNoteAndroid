package com.garagenote_android

import android.app.Application
import com.garagenote_android.app.di.AppContainer
import com.garagenote_android.app.di.DefaultAppContainer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first

class GarageNoteApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
        CoroutineScope(Dispatchers.IO).launch {
            val enabled = container.settingsUseCase.notificationsEnabled.first()
            val items = container.expirationUseCase.list()
            container.notificationScheduler.rescheduleAll(items, enabled)
        }
    }
}

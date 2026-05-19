package com.garagenote_android.infrastructure.notifications

import android.content.Context
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.garagenote_android.shared.domain.ExpirationItem
import java.time.ZoneId
import java.util.concurrent.TimeUnit

class NotificationScheduler(
    private val context: Context
) {
    private val workManager = WorkManager.getInstance(context)

    fun scheduleReminder(item: ExpirationItem) {
        val now = System.currentTimeMillis()
        val triggerAt = item.reminderDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        val delayMs = (triggerAt - now).coerceAtLeast(0)

        val data = Data.Builder()
            .putString(ReminderWorker.KEY_TYPE, item.type.name)
            .build()

        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delayMs, TimeUnit.MILLISECONDS)
            .setInputData(data)
            .addTag(tagFor(item.type.name))
            .build()

        workManager.enqueueUniqueWork(uniqueNameFor(item.type.name), ExistingWorkPolicy.REPLACE, request)
    }

    fun cancelReminder(type: String) {
        workManager.cancelUniqueWork(uniqueNameFor(type))
    }

    fun rescheduleAll(items: List<ExpirationItem>, enabled: Boolean) {
        if (!enabled) {
            items.forEach { cancelReminder(it.type.name) }
            return
        }
        items.forEach { scheduleReminder(it) }
    }

    private fun uniqueNameFor(type: String) = "expiration_reminder_$type"
    private fun tagFor(type: String) = "expiration_reminder_tag_$type"
}

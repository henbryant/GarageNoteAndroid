package com.garagenote_android.infrastructure.notifications

import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.garagenote_android.R
import com.garagenote_android.shared.domain.ExpirationType
import com.garagenote_android.shared.domain.displayName

class ReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val type = inputData.getString(KEY_TYPE) ?: return Result.failure()
        val label = runCatching { ExpirationType.valueOf(type) }.getOrNull()?.displayName() ?: type
        NotificationChannels.ensureCreated(applicationContext)
        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val notification = NotificationCompat.Builder(applicationContext, NotificationChannels.REMINDER_CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("期限リマインド")
            .setContentText("$label の期限が近づいています")
            .setAutoCancel(true)
            .build()
        manager.notify(type.hashCode(), notification)
        return Result.success()
    }

    companion object {
        const val KEY_TYPE = "type"
    }
}

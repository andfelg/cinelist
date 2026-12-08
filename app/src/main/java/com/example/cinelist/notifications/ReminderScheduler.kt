package com.example.cinelist.notifications

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object ReminderScheduler {

    fun scheduleDailyReminder(context: Context) {
        val request = PeriodicWorkRequestBuilder<PendingMoviesWorker>(1, TimeUnit.DAYS)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            PendingMoviesWorker.UNIQUE_WORK_NAME,
            // UPDATE reemplaza el trabajo anterior si cambian sus parámetros.
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    /**
     * Ejecuta la comprobación una sola vez, de inmediato.
     * Útil para probar el recordatorio sin esperar el intervalo diario.
     */
    fun runReminderNow(context: Context) {
        val request = OneTimeWorkRequestBuilder<PendingMoviesWorker>()
            .build()

        WorkManager.getInstance(context).enqueue(request)
    }
}

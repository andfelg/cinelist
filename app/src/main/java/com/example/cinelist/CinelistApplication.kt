package com.example.cinelist

import android.app.Application
import com.example.cinelist.notifications.NotificationHelper
import com.example.cinelist.notifications.ReminderScheduler

class CinelistApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        NotificationHelper.createChannel(this)
        ReminderScheduler.scheduleDailyReminder(this)

        // Solo en debug: ejecuta el recordatorio al abrir la app para poder probarlo.
        if (BuildConfig.DEBUG) {
            ReminderScheduler.runReminderNow(this)
        }
    }
}

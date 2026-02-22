package com.uddit.clawassistant

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ClawApp : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)

            // Chat messages
            val chatChannel = NotificationChannel(
                CHANNEL_CHAT,
                "Chat Messages",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Messages from your AI assistant"
            }

            // Reminders
            val reminderChannel = NotificationChannel(
                CHANNEL_REMINDER,
                "Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "AI-scheduled reminders"
                enableVibration(true)
            }

            // Alarms
            val alarmChannel = NotificationChannel(
                CHANNEL_ALARM,
                "Alarms",
                NotificationManager.IMPORTANCE_MAX
            ).apply {
                description = "AI-triggered alarms"
                enableVibration(true)
                setBypassDnd(true)
            }

            manager.createNotificationChannels(listOf(chatChannel, reminderChannel, alarmChannel))
        }
    }

    companion object {
        const val CHANNEL_CHAT = "claw_chat"
        const val CHANNEL_REMINDER = "claw_reminder"
        const val CHANNEL_ALARM = "claw_alarm"
    }
}

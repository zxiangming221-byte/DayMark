package com.daymark.worker

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.daymark.DayMarkApp
import com.daymark.data.repository.HabitRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first

/**
 * BroadcastReceiver for daily reminder notifications.
 * Scheduled via WorkManager or AlarmManager.
 */
class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        checkAndNotify(context)
    }

    private fun checkAndNotify(context: Context) {
        CoroutineScope(Dispatchers.IO).launch {
            val app = context.applicationContext as DayMarkApp
            val repository = HabitRepository(app.database)

            val habits = repository.observeHabits().first()
            val today = repository.todayKey()

            val unchecked = habits.filter { habit ->
                !repository.isCheckedToday(habit.id)
            }

            if (unchecked.isEmpty()) return@launch

            val habitNames = unchecked.take(3).joinToString("、") { it.name }
            val suffix = if (unchecked.size > 3) " 等 ${unchecked.size} 个习惯" else ""

            val openIntent = Intent(context, com.daymark.MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context, 0, openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(context, DayMarkApp.CHANNEL_REMINDERS)
                .setSmallIcon(android.R.drawable.ic_dialog_info) // TODO: custom icon
                .setContentTitle("别忘了打卡哦")
                .setContentText("$habitNames$suffix 还没完成")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .build()

            NotificationManagerCompat.from(context).notify(1001, notification)
        }
    }
}

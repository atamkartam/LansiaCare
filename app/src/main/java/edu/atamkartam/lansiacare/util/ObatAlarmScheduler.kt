package edu.atamkartam.lansiacare.util

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import edu.atamkartam.lansiacare.domain.model.Obat
import edu.atamkartam.lansiacare.receivers.ObatAlarmReceiver
import java.util.Calendar

object ObatAlarmScheduler {

    fun scheduleAlarm(context: Context, obat: Obat) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(context, ObatAlarmReceiver::class.java).apply {
            putExtra("EXTRA_OBAT_ID", obat.id)
            putExtra("EXTRA_OBAT_NAME", obat.name)
            putExtra("EXTRA_OBAT_DOSAGE", obat.dosage)
            putExtra("EXTRA_OBAT_TIME", obat.time)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            obat.id.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val timeParts = obat.time.split(":")
        if (timeParts.size == 2) {
            val hour = timeParts[0].toInt()
            val minute = timeParts[1].toInt()

            val calendar = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, hour)
                set(Calendar.MINUTE, minute)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }

            if (calendar.timeInMillis < System.currentTimeMillis()) {
                calendar.add(Calendar.DAY_OF_YEAR, 1)
            }

            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                pendingIntent
            )
        }
    }

    fun cancelAlarm(context: Context, obat: Obat) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ObatAlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            obat.id.hashCode(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent)
        }
    }
}
package edu.atamkartam.lansiacare.receivers



import android.content.BroadcastReceiver

import android.content.Context

import android.content.Intent

import edu.atamkartam.lansiacare.util.ObatNotificationHelper



class ObatAlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val obatName = intent.getStringExtra("EXTRA_OBAT_NAME") ?: "Obat"

        val obatDosage = intent.getStringExtra("EXTRA_OBAT_DOSAGE") ?: ""



        val title = "Saatnya Minum Obat!"

        val message = "$obatName - $obatDosage"

        ObatNotificationHelper.showNotification(context, title, message)

    }

}
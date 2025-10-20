package com.appgato.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.appgato.data.AppDatabase
import com.appgato.data.PreferencesManager
import com.appgato.notifications.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // Reprogramar todas las alarmas después del reinicio
            val database = AppDatabase.getDatabase(context)
            val prefsManager = PreferencesManager(context)
            val notificationHelper = NotificationHelper(context)
            
            CoroutineScope(Dispatchers.IO).launch {
                val mealTimes = database.mealTimeDao().getAllMealTimesList()
                val catName = prefsManager.catName
                
                mealTimes.forEach { mealTime ->
                    if (mealTime.enabled) {
                        notificationHelper.scheduleNotification(mealTime, catName)
                    }
                }
            }
        }
    }
}

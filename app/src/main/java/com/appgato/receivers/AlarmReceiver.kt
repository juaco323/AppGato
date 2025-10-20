package com.appgato.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import android.util.Log
import com.appgato.data.MealTime
import com.appgato.notifications.NotificationHelper
import java.util.*

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Adquirir WakeLock para asegurar que el dispositivo se despierte
        val powerManager = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        val wakeLock = powerManager.newWakeLock(
            PowerManager.PARTIAL_WAKE_LOCK,
            "AppGato::AlarmWakelock"
        )
        wakeLock.acquire(60000) // 1 minuto
        
        try {
            val catName = intent.getStringExtra("cat_name") ?: ""
            val hour = intent.getIntExtra("hour", 0)
            val minute = intent.getIntExtra("minute", 0)
            val mealTimeId = intent.getIntExtra("meal_time_id", 0)
            
            val time = String.format(Locale.getDefault(), "%02d:%02d", hour, minute)
            
            Log.d("AlarmReceiver", "Notificación disparada a las $time para $catName")
            
            // Mostrar la notificación
            val notificationHelper = NotificationHelper(context)
            notificationHelper.showNotification(catName, time)
            
            // Reprogramar para el día siguiente (alarma diaria)
            if (mealTimeId > 0) {
                val mealTime = MealTime(id = mealTimeId, hour = hour, minute = minute)
                notificationHelper.scheduleNotification(mealTime, catName)
                Log.d("AlarmReceiver", "Alarma reprogramada para mañana a las $time")
            }
        } catch (e: Exception) {
            Log.e("AlarmReceiver", "Error al procesar alarma: ${e.message}")
            e.printStackTrace()
        } finally {
            // Liberar WakeLock
            if (wakeLock.isHeld) {
                wakeLock.release()
            }
        }
    }
}

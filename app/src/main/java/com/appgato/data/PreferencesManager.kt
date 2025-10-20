package com.appgato.data

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("appgato_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_CAT_NAME = "cat_name"
        private const val KEY_FIRST_RUN = "first_run"
        private const val KEY_PORTIONS_PER_DAY = "portions_per_day"
        private const val KEY_CURRENT_PORTIONS = "current_portions"
    }

    var isFirstRun: Boolean
        get() = prefs.getBoolean(KEY_FIRST_RUN, true)
        set(value) = prefs.edit().putBoolean(KEY_FIRST_RUN, value).apply()

    var catName: String
        get() = prefs.getString(KEY_CAT_NAME, "") ?: ""
        set(value) = prefs.edit().putString(KEY_CAT_NAME, value).apply()

    var portionsPerDay: Int
        get() = prefs.getInt(KEY_PORTIONS_PER_DAY, 2)
        set(value) = prefs.edit().putInt(KEY_PORTIONS_PER_DAY, value).apply()

    var currentPortions: Int
        get() = prefs.getInt(KEY_CURRENT_PORTIONS, 0)
        set(value) = prefs.edit().putInt(KEY_CURRENT_PORTIONS, value).apply()
}

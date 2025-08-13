// src/main/java/edu/atamkartam/lansiacare/util/PrefsManager.kt

package edu.atamkartam.lansiacare.util

import android.content.Context
import android.content.SharedPreferences

object PrefsManager {
    private const val PREF_NAME = "app_prefs"
    private const val KEY_IS_FIRST_LAUNCH = "is_first_launch"

    private fun getSharedPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Mengecek apakah ini pertama kali aplikasi diluncurkan.
     * Default value adalah true jika belum pernah diset.
     */
    fun isFirstLaunch(context: Context): Boolean {
        return getSharedPreferences(context).getBoolean(KEY_IS_FIRST_LAUNCH, true)
    }

    /**
     * Mengubah status peluncuran pertama.
     */
    fun setFirstLaunch(context: Context, isFirst: Boolean) {
        getSharedPreferences(context).edit().putBoolean(KEY_IS_FIRST_LAUNCH, isFirst).apply()
    }
}
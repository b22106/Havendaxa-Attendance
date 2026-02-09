package com.example.havendaxa_attendance.SharePrefrence

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "app_preferences"
    }

    // Save any String
    fun putString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    // Save any Boolean
    fun putBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    // Save any Int
    fun putInt(key: String, value: Int) {
        prefs.edit().putInt(key, value).apply()
    }

    // Save any Float
    fun putFloat(key: String, value: Float) {
        prefs.edit().putFloat(key, value).apply()
    }

    // Save any Long
    fun putLong(key: String, value: Long) {
        prefs.edit().putLong(key, value).apply()
    }

    // Retrieve String
    fun getString(key: String, default: String? = null): String? {
        return prefs.getString(key, default)
    }

    // Retrieve Boolean
    fun getBoolean(key: String, default: Boolean = false): Boolean {
        return prefs.getBoolean(key, default)
    }

    // Retrieve Int
    fun getInt(key: String, default: Int = 0): Int {
        return prefs.getInt(key, default)
    }

    // Retrieve Float
    fun getFloat(key: String, default: Float = 0f): Float {
        return prefs.getFloat(key, default)
    }

    // Retrieve Long
    fun getLong(key: String, default: Long = 0L): Long {
        return prefs.getLong(key, default)
    }

    // Remove a specific key
    fun remove(key: String) {
        prefs.edit().remove(key).apply()
    }

    // Clear all data
    fun clearAll() {
        prefs.edit().clear().apply()
    }






}


package com.example.havendaxa_attendance.SharePrefrence

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.example.havendaxa_attendance.Data.Meeting
import com.example.havendaxa_attendance.adapters.LocalDateAdapter
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import java.time.LocalDate

// --- SharedPreferencesManager ---
@RequiresApi(Build.VERSION_CODES.O)
object SharedPreferencesManager {
    private const val PREFS_NAME = "MeetingPrefs"
    private const val MEETINGS_KEY = "meetings_list"

    private val gson: Gson by lazy {
        GsonBuilder()
            .registerTypeAdapter(LocalDate::class.java, LocalDateAdapter())
            .create()
    }

    fun saveMeetings(context: Context, meetings: List<Meeting>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        try {
            val jsonMeetings = gson.toJson(meetings)
            prefs.edit().putString(MEETINGS_KEY, jsonMeetings).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun loadMeetings(context: Context): MutableList<Meeting> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonMeetings = prefs.getString(MEETINGS_KEY, null)
        return if (jsonMeetings != null) {
            try {
                val type = object : TypeToken<MutableList<Meeting>>() {}.type
                gson.fromJson(jsonMeetings, type) ?: mutableListOf()
            } catch (e: Exception) {
                e.printStackTrace()
                mutableListOf()
            }
        } else {
            mutableListOf()
        }
    }
}
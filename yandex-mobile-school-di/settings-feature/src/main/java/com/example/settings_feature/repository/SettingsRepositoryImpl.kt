package com.example.settings_feature.repository

import android.content.Context
import com.example.settings_feature.di.SettingsActivityScope
import javax.inject.Inject

@SettingsActivityScope
class SettingsRepositoryImpl @Inject constructor(private val context: Context) :
  SettingsRepository {

  override fun setDarkMode(enabled: Boolean) {
    val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    sharedPreferences.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
  }

  override fun isDarkModeEnabled(): Boolean {
    val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    return sharedPreferences.getBoolean(KEY_DARK_MODE, false)
  }

  override fun setNotificationsEnabled(enabled: Boolean) {
    val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    sharedPreferences.edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply()
  }

  override fun areNotificationsEnabled(): Boolean {
    val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    return sharedPreferences.getBoolean(KEY_NOTIFICATIONS_ENABLED, true)
  }

  override fun setLanguage(language: String) {
    val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    sharedPreferences.edit().putString(KEY_LANGUAGE, language).apply()
  }

  override fun getLanguage(): String {
    val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    return sharedPreferences.getString(KEY_LANGUAGE, "en") ?: "en"
  }

  override fun resetAllSettings() {
    val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    sharedPreferences.edit().clear().apply()
  }

  companion object {
    private const val PREF_NAME = "settings_prefs"
    private const val KEY_DARK_MODE = "dark_mode"
    private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
    private const val KEY_LANGUAGE = "language"

  }
}

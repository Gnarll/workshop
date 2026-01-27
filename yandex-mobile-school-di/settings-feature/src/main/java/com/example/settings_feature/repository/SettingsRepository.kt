package com.example.settings_feature.repository

/**
 * Interface for the SettingsRepository.
 * This will be used for dependency injection in the future.
 */
interface SettingsRepository {
  fun setDarkMode(enabled: Boolean)
  fun isDarkModeEnabled(): Boolean
  fun setNotificationsEnabled(enabled: Boolean)
  fun areNotificationsEnabled(): Boolean
  fun setLanguage(language: String)
  fun getLanguage(): String
  fun resetAllSettings()
}

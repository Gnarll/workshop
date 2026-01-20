package com.yandex.mobile_school.example

import android.app.Application
import android.content.Context
import com.yandex.mobile_school.example.data.repository.SettingsRepositoryImpl
import com.yandex.mobile_school.example.di.AppComponent
import com.yandex.mobile_school.example.di.DaggerAppComponent

class YandexMobileSchoolApplication : Application() {

  private val useMockRepositories = true

  lateinit var appComponent: AppComponent

  override fun onCreate() {
    super.onCreate()
    appComponent = DaggerAppComponent.factory().create(this)

//    if (useMockRepositories) {
//      // Initialize mock data
//      MockUserRepository.loadAllUsersFromPrefs(this)
//    }
  }

  override fun onTerminate() {
    super.onTerminate()

    // Save mock data when the app is terminated
//    if (useMockRepositories) {
//      MockUserRepository.saveAllUsersToPrefs(this)
//    }
  }

  companion object {

//    fun getUserRepository(): UserRepository {
//      return MockUserRepository
//    }

    fun getSettingsRepository() = SettingsRepositoryImpl.getInstance()
  }
}


val Context.appComponent: AppComponent
  get() = when (this) {
    is YandexMobileSchoolApplication -> this.appComponent
    else -> (this.applicationContext as YandexMobileSchoolApplication).appComponent
  }

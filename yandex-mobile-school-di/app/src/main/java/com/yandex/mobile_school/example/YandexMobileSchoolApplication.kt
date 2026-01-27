package com.yandex.mobile_school.example

import android.app.Application
import android.content.Context
import com.example.settings_feature.di.SettingsComponent
import com.example.settings_feature.di.SettingsComponentProvider
import com.yandex.mobile_school.example.di.components.AppComponent
import com.yandex.mobile_school.example.di.components.DaggerAppComponent

class YandexMobileSchoolApplication : SettingsComponentProvider, Application() {
  override fun provideSettingsComponent(): SettingsComponent =
    appComponent.provideSettingsComponentFactory().create()


  lateinit var appComponent: AppComponent
    private set

  override fun onCreate() {
    super.onCreate()
    appComponent = DaggerAppComponent.factory().create(this)
  }

}


val Context.appComponent: AppComponent
  get() = when (this) {
    is YandexMobileSchoolApplication -> this.appComponent
    else -> (this.applicationContext as YandexMobileSchoolApplication).appComponent
  }

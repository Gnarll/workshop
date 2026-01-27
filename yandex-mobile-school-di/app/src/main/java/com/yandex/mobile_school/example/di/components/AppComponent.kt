package com.yandex.mobile_school.example.di.components

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.example.core.CoreModule
import com.example.settings_feature.di.SettingsComponent
import com.yandex.mobile_school.example.di.modules.RepositoryAppModule
import com.yandex.mobile_school.example.di.modules.RetrofitClientModule
import com.yandex.mobile_school.example.di.modules.SubcomponentsModule
import com.yandex.mobile_school.example.di.modules.TestingModule
import com.yandex.mobile_school.example.di.modules.ViewModelModule
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
  modules = [RepositoryAppModule::class, ViewModelModule::class,
    RetrofitClientModule::class, TestingModule::class, CoreModule::class, SubcomponentsModule::class],
)
interface AppComponent {

  fun provideViewModelFactory(): ViewModelProvider.Factory
  fun provideSettingsComponentFactory(): SettingsComponent.Factory


  @Component.Factory
  interface Factory {
    fun create(@BindsInstance context: Context): AppComponent
  }
}
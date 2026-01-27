package com.example.settings_feature.di

import androidx.lifecycle.ViewModel
import com.example.core.ViewModelKey
import com.example.settings_feature.repository.SettingsRepository
import com.example.settings_feature.repository.SettingsRepositoryImpl
import com.example.settings_feature.ui.ComposeSettingsViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface SettingsModule {
  @Binds
  fun bindSettingsRepositoryImpl(settingsRepository: SettingsRepositoryImpl): SettingsRepository

  @Binds
  @IntoMap
  @ViewModelKey(ComposeSettingsViewModel::class)
  fun bindComposeSettingsViewModel(profileViewModel: ComposeSettingsViewModel): ViewModel
}
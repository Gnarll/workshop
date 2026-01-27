package com.example.settings_feature.di

import com.example.settings_feature.ComposeSettingsActivity
import dagger.Subcomponent

@SettingsActivityScope
@Subcomponent(modules = [SettingsModule::class])
interface SettingsComponent {

  fun inject(composeSettingsActivity: ComposeSettingsActivity)

  @Subcomponent.Factory
  interface Factory {
    fun create(): SettingsComponent
  }
}
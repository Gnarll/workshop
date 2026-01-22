package com.yandex.mobile_school.example.di.modules

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.yandex.mobile_school.example.di.DaggerViewModelFactory
import com.yandex.mobile_school.example.di.annotations.ViewModelKey
import com.yandex.mobile_school.example.ui.compose.ComposeSettingsViewModel
import com.yandex.mobile_school.example.ui.login.LoginViewModel
import com.yandex.mobile_school.example.ui.profile.ProfileDetailsViewModel
import com.yandex.mobile_school.example.ui.profile.ProfileViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface ViewModelModule {
  @Binds
  @IntoMap
  @ViewModelKey(LoginViewModel::class)
  fun bindLoginViewModel(loginViewModel: LoginViewModel): ViewModel

  @Binds
  @IntoMap
  @ViewModelKey(ProfileViewModel::class)
  fun bindProfileViewModel(profileViewModel: ProfileViewModel): ViewModel

  @Binds
  @IntoMap
  @ViewModelKey(ProfileDetailsViewModel::class)
  fun bindProfileDetailsViewModel(profileViewModel: ProfileDetailsViewModel): ViewModel
  
  @Binds
  @IntoMap
  @ViewModelKey(ComposeSettingsViewModel::class)
  fun bindComposeSettingsViewModel(profileViewModel: ComposeSettingsViewModel): ViewModel

  @Binds
  fun bindDaggerViewModelFactory(daggerViewModelFactory: DaggerViewModelFactory): ViewModelProvider.Factory
}
package com.yandex.mobile_school.example.di.modules

import com.yandex.mobile_school.example.data.repository.MockUserRepository
import com.yandex.mobile_school.example.data.repository.SettingsRepository
import com.yandex.mobile_school.example.data.repository.SettingsRepositoryImpl
import com.yandex.mobile_school.example.data.repository.UserRepository
import com.yandex.mobile_school.example.data.repository.UserRepositoryImpl
import com.yandex.mobile_school.example.di.annotations.environment.Mock
import com.yandex.mobile_school.example.di.annotations.environment.Prod
import dagger.Binds
import dagger.Module

@Module
interface RepositoryModule {
  @Binds
  @Mock
  fun bindMockUserRepository(mockUserRepository: MockUserRepository): UserRepository

  @Binds
  @Prod
  fun bindUserRepositoryImpl(userRepository: UserRepositoryImpl): UserRepository

  @Binds
  fun bindSettingsRepositoryImpl(settingsRepository: SettingsRepositoryImpl): SettingsRepository
}
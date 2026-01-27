package com.yandex.mobile_school.example.di.modules

import com.yandex.mobile_school.example.data.repository.UserRepository
import com.yandex.mobile_school.example.di.annotations.environment.Mock
import dagger.Binds
import dagger.Module

@Module
interface TestingModule {
  @Binds
  fun bindUserRepository(@Mock repository: UserRepository): UserRepository
}
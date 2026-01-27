package com.yandex.mobile_school.example.di.modules

import com.yandex.mobile_school.example.data.repository.MockUserRepository
import com.yandex.mobile_school.example.data.repository.UserRepository
import com.yandex.mobile_school.example.data.repository.UserRepositoryImpl
import com.yandex.mobile_school.example.di.annotations.environment.Mock
import com.yandex.mobile_school.example.di.annotations.environment.Prod
import dagger.Binds
import dagger.Module

@Module
interface RepositoryAppModule {
  @Binds
  @Mock
  fun bindMockUserRepository(mockUserRepository: MockUserRepository): UserRepository

  @Binds
  @Prod
  fun bindUserRepositoryImpl(userRepositoryImpl: UserRepositoryImpl): UserRepository

}
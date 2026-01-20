package com.yandex.mobile_school.example.di

import com.yandex.mobile_school.example.data.repository.MockUserRepository
import com.yandex.mobile_school.example.data.repository.UserRepository
import dagger.Binds
import dagger.Module

@Module
interface RepositoryModule {
  @Binds
  fun bindMockUserRepository(mockUserRepository: MockUserRepository): UserRepository
}
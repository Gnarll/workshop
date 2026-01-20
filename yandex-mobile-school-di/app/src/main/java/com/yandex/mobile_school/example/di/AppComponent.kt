package com.yandex.mobile_school.example.di

import android.content.Context
import com.yandex.mobile_school.example.ui.login.LoginFragment
import dagger.BindsInstance
import dagger.Component

@Component(modules = [RepositoryModule::class, ViewModelModule::class])
interface AppComponent {

  fun inject(loginFragment: LoginFragment)

  @Component.Factory
  interface Factory {
    fun create(@BindsInstance context: Context): AppComponent
  }
}
package com.yandex.mobile_school.example.di

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.yandex.mobile_school.example.di.modules.RepositoryModule
import com.yandex.mobile_school.example.di.modules.RetrofitClientModule
import com.yandex.mobile_school.example.di.modules.TestingModule
import com.yandex.mobile_school.example.di.modules.ViewModelModule
import com.yandex.mobile_school.example.ui.login.LoginFragment
import com.yandex.mobile_school.example.ui.profile.ProfileDetailsFragment
import com.yandex.mobile_school.example.ui.profile.ProfileFragment
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
  modules = [RepositoryModule::class, ViewModelModule::class,
    RetrofitClientModule::class, TestingModule::class]
)
interface AppComponent {

  fun provideViewModelFactory(): ViewModelProvider.Factory
  fun inject(loginFragment: LoginFragment)
  fun inject(profileFragment: ProfileFragment)
  fun inject(profileFragment: ProfileDetailsFragment)

  @Component.Factory
  interface Factory {
    fun create(@BindsInstance context: Context): AppComponent
  }
}
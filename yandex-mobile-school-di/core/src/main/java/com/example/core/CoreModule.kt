package com.example.core

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dagger.Module
import dagger.Provides
import javax.inject.Provider

@Module
object CoreModule {
  @Provides
  fun provideViewModelFactory(
    creators: Map<Class<out ViewModel>,
        @JvmSuppressWildcards Provider<ViewModel>>
  ): ViewModelProvider.Factory =
    DaggerViewModelFactory(creators)
}
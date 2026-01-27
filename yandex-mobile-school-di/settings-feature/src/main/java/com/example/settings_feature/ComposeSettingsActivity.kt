package com.example.settings_feature

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.core.CoreModule
import com.example.settings_feature.di.SettingsComponent
import com.example.settings_feature.di.SettingsComponentProvider
import com.example.settings_feature.ui.ComposeSettingsScreen
import com.example.settings_feature.ui.LocalViewModelFactory
import javax.inject.Inject
import javax.inject.Provider

/**
 * Activity that hosts the Compose Settings screen.
 * This demonstrates how to integrate Jetpack Compose with an existing XML-based app.
 */

class ComposeSettingsActivity : ComponentActivity() {
  @Inject
  lateinit var localCreators: Map<Class<out ViewModel>,
      @JvmSuppressWildcards Provider<ViewModel>>

  lateinit var activityComponent: SettingsComponent
    private set


  lateinit var viewModelFactory: ViewModelProvider.Factory


  override fun onCreate(savedInstanceState: Bundle?) {
    activityComponent = (application as SettingsComponentProvider).provideSettingsComponent()
      .apply { inject(this@ComposeSettingsActivity) }

    viewModelFactory = CoreModule.provideViewModelFactory(localCreators)

    super.onCreate(savedInstanceState)


    setContent {
      MaterialTheme {
        Surface(
          modifier = Modifier.fillMaxSize(),
          color = MaterialTheme.colorScheme.background
        ) {


          CompositionLocalProvider(
            LocalViewModelFactory provides viewModelFactory
          ) {
            ComposeSettingsScreen(
              onNavigateBack = { finish() }
            )
          }
        }
      }
    }
  }
}
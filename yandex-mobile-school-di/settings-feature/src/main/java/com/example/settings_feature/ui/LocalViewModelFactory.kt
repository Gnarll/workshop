package com.example.settings_feature.ui

import androidx.compose.runtime.compositionLocalOf
import androidx.lifecycle.ViewModelProvider

val LocalViewModelFactory =
  compositionLocalOf<ViewModelProvider.Factory> { error("No view model factory provided") }
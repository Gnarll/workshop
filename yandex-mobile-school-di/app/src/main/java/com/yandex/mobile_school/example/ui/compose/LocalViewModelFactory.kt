package com.yandex.mobile_school.example.ui.compose

import androidx.compose.runtime.compositionLocalOf
import androidx.lifecycle.ViewModelProvider

val LocalViewModelFactory =
  compositionLocalOf<ViewModelProvider.Factory> { error("No view model factory provided") }
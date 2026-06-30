package com.example.ble_device.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ble_device.domain.model.Resource

@Composable
fun WatchStatsScreen(
    modifier: Modifier = Modifier,
    vm: WatchStatsViewModel = viewModel(factory = WatchStatsViewModel.Factory),
) {
    val state = vm.state.collectAsState().value

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
            when (state) {
                is Resource.Loading -> {
                    Text(text = state.message ?: "Loading")
                }

                is Resource.Error -> {
                    Text(text = state.errMessage)
                }

                is Resource.Success<*> -> {
                    Text(text = state.data.toString())
                }
            }
        }
        Button(onClick = vm::startScan) {
            Text(text = "Scan")
        }
    }
}
package com.example.ble_device.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ble_device.di.AppServiceLocator
import com.example.ble_device.domain.WatchDataReceiveManager
import com.example.ble_device.domain.model.ConnectionState
import com.example.ble_device.domain.model.Resource
import com.example.ble_device.domain.model.WatchData
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn


class WatchStatsViewModel(private val watchDataReceiveManager: WatchDataReceiveManager) :
    ViewModel() {

    val state: StateFlow<Resource<WatchData>> = watchDataReceiveManager.data.stateIn(
        scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000L),
        Resource.Loading(
            message = "Initial loading",
            data = WatchData(0, 0, 0, ConnectionState.CurrentlyInitializing)
        )
    )

    fun startScan() {
        watchDataReceiveManager.startReceiving()
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                WatchStatsViewModel(watchDataReceiveManager = AppServiceLocator.provideWatchDataReceiveManager())
            }
        }
    }
}
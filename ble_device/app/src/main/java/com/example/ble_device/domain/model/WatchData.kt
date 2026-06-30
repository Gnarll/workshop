package com.example.ble_device.domain.model

data class WatchData(
    val heartBeat: Int,
    val calories: Int,
    val steps: Int,
    val connectionState: ConnectionState
)

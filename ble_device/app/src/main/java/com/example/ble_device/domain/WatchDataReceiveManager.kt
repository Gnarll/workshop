package com.example.ble_device.domain

import com.example.ble_device.domain.model.Resource
import com.example.ble_device.domain.model.WatchData
import kotlinx.coroutines.flow.SharedFlow

interface WatchDataReceiveManager {
    val data: SharedFlow<Resource<WatchData>>
    fun startReceiving()

    fun reconnect()

    fun disconnect()


    fun closeConnection()
}
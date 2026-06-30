package com.example.ble_device.domain

import android.bluetooth.BluetoothDevice
import com.example.ble_device.domain.model.Resource
import com.example.ble_device.domain.model.WatchData
import kotlinx.coroutines.flow.SharedFlow

interface WatchDataReceiveManager {

    val data: SharedFlow<Resource<WatchData>>

    fun startReceiving()

    fun connect(device: BluetoothDevice)

    fun reconnect()

    fun disconnect()

    fun closeConnection()
}
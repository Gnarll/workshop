package com.example.ble_device.di

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.companion.CompanionDeviceManager
import android.content.Context

object AppServiceLocator {
    private lateinit var applicationContext: Context

    fun init(context: Context) {
        applicationContext = context.applicationContext
    }

    private val deviceManager: CompanionDeviceManager
            by lazy { applicationContext.getSystemService(Context.COMPANION_DEVICE_SERVICE) as CompanionDeviceManager }

    private val bluetoothManager: BluetoothManager by lazy {
        applicationContext.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
    }
    private val bluetoothAdapter: BluetoothAdapter by lazy {
        bluetoothManager.adapter
    }

    fun provideDeviceManager(): CompanionDeviceManager = deviceManager
    fun provideBluetoothAdapter(): BluetoothAdapter = bluetoothAdapter
}
package com.example.ble_device.di

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.companion.CompanionDeviceManager
import android.content.Context
import com.example.ble_device.data.WatchDataReceiveManagerImpl
import com.example.ble_device.domain.WatchDataReceiveManager

object AppServiceLocator {
    private lateinit var applicationContext: Context

    fun init(appContext: Context) {
        applicationContext = appContext.applicationContext
    }

    private val deviceManager: CompanionDeviceManager
            by lazy { applicationContext.getSystemService(Context.COMPANION_DEVICE_SERVICE) as CompanionDeviceManager }

    private val bluetoothManager: BluetoothManager by lazy {
        applicationContext.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
    }
    private val bluetoothAdapter: BluetoothAdapter by lazy {
        bluetoothManager.adapter
    }

    private val watchDataReceiveManager: WatchDataReceiveManager by lazy {
        WatchDataReceiveManagerImpl(
            bluetoothAdapter = bluetoothAdapter,
            context = applicationContext
        )
    }

    fun provideDeviceManager(): CompanionDeviceManager = deviceManager
    fun provideBluetoothAdapter(): BluetoothAdapter = bluetoothAdapter
    fun provideContext(): Context = applicationContext
    fun provideWatchDataReceiveManager(): WatchDataReceiveManager = watchDataReceiveManager
}
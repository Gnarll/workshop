package com.example.ble_device.data

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothProfile
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanFilter
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.Context
import android.util.Log
import com.example.ble_device.domain.WatchDataReceiveManager
import com.example.ble_device.domain.model.ConnectionState
import com.example.ble_device.domain.model.Resource
import com.example.ble_device.domain.model.WatchData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

@SuppressLint("MissingPermission")
class WatchDataReceiveManagerImpl(
    private val bluetoothAdapter: BluetoothAdapter,
    private val context: Context
) :
    WatchDataReceiveManager {

    private val DEVICE_NAME = "Xiaomi Smart Band 9 BBDA"
    private val _data = MutableSharedFlow<Resource<WatchData>>()
    override val data: SharedFlow<Resource<WatchData>>
        get() = _data.asSharedFlow()

    private val bleScanner by lazy { bluetoothAdapter.bluetoothLeScanner }

    private val scanSettings = ScanSettings.Builder()
        .setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY)
        .build()

    private var gatt: BluetoothGatt? = null

    private var isScanning = false

    private val coroutineScope: CoroutineScope = CoroutineScope(Dispatchers.IO)

    private val scanCallback = object : ScanCallback() {

        override fun onScanFailed(errorCode: Int) {
            println("Scan fail ${errorCode}")
        }

        override fun onScanResult(
            callbackType: Int,
            result: ScanResult
        ) {

            Log.d(
                "BLE",
                "name=${result.device.name}, address=${result.device.address}, rssi=${result.rssi}"
            )

            coroutineScope.launch {
                _data.emit(Resource.Loading(message = "Connecting to device..."))
            }

            if (isScanning) {
                result.device.connectGatt(
                    context,
                    false,
                    gattCallback,
                    BluetoothDevice.TRANSPORT_LE
                )
                isScanning = false
                bleScanner.stopScan(this)
            }
        }
    }

    private var currentConnectionAttempt = 1
    private var MAX_CONNECTION_ATTEMPTS = 5
    private val gattCallback = object : BluetoothGattCallback() {
        override fun onConnectionStateChange(
            gatt: BluetoothGatt,
            status: Int,
            newState: Int
        ) {
            if (status == BluetoothGatt.GATT_SUCCESS) {
                when (newState) {
                    BluetoothProfile.STATE_CONNECTED -> {
                        coroutineScope.launch {
                            _data.emit(Resource.Loading(message = "Discovering services..."))
                        }
                        gatt.discoverServices()
                        this@WatchDataReceiveManagerImpl.gatt = gatt
                    }

                    BluetoothProfile.STATE_DISCONNECTED -> {
                        coroutineScope.launch {
                            _data.emit(
                                Resource.Success(
                                    WatchData(
                                        0,
                                        0,
                                        0,
                                        ConnectionState.Disconnected
                                    )
                                )
                            )
                        }
                        gatt.close()
                        currentConnectionAttempt++
                    }
                }
            } else {
                gatt.close()
                currentConnectionAttempt++

                coroutineScope.launch {
                    _data.emit(Resource.Loading(message = "Attempting to connect ${currentConnectionAttempt}/${MAX_CONNECTION_ATTEMPTS}"))
                }

                if (currentConnectionAttempt <= MAX_CONNECTION_ATTEMPTS) {
                    startReceiving()
                } else {
                    coroutineScope.launch {
                        _data.emit(Resource.Error(errMessage = "Couldn't connect to ble device"))
                    }
                }
            }
        }

        override fun onServicesDiscovered(gatt: BluetoothGatt, status: Int) {
            gatt.printGattTable()

            coroutineScope.launch {
                _data.emit(Resource.Loading(message = "Adjusting MTU space..."))
            }

            gatt.requestMtu(517)
        }

        override fun onMtuChanged(gatt: BluetoothGatt, mtu: Int, status: Int) {
//            val characteristic = findCharacteristic()
        }

    }

    private val scanFilters = listOf(
        ScanFilter.Builder()
            .setDeviceName(DEVICE_NAME)
            .build()
    )

    private fun findCharacteristic(
        serviceUuid: String,
        characteristicUuid: String
    ): BluetoothGattCharacteristic? {
        return gatt?.services?.find { service ->
            service.uuid.toString() == serviceUuid
        }?.characteristics?.find { characteristic ->
            characteristic.uuid.toString() == characteristicUuid
        }
    }

    override fun startReceiving() {
        coroutineScope.launch {
            _data.emit(Resource.Loading(message = "Scanning Ble devices..."))
        }
        isScanning = true
        bleScanner.startScan(null, scanSettings, scanCallback)
    }

    override fun reconnect() {
        TODO("Not yet implemented")
    }

    override fun disconnect() {
        TODO("Not yet implemented")
    }

    override fun closeConnection() {
        TODO("Not yet implemented")
    }
}
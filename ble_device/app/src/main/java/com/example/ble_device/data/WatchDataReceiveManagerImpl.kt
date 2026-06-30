package com.example.ble_device.data

import android.annotation.SuppressLint
import android.app.Activity
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothProfile
import android.companion.AssociationRequest
import android.companion.BluetoothLeDeviceFilter
import android.companion.CompanionDeviceManager
import android.content.Context
import android.content.IntentSender
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.example.ble_device.domain.WatchDataReceiveManager
import com.example.ble_device.domain.model.ConnectionState
import com.example.ble_device.domain.model.Resource
import com.example.ble_device.domain.model.WatchData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

@SuppressLint("MissingPermission")
class WatchDataReceiveManagerImpl(
    private val appContext: Context,
    private val activityContext: Activity
) : WatchDataReceiveManager {

    private val _data = MutableSharedFlow<Resource<WatchData>>()
    override val data: SharedFlow<Resource<WatchData>> = _data

    private val coroutineScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    private val companionDeviceManager =
        appContext.getSystemService(CompanionDeviceManager::class.java)

    private var gatt: BluetoothGatt? = null

    private var currentAttempt = 0
    private val maxAttempts = 5

    companion object {
        const val REQUEST_CODE_ASSOCIATE = 1001
    }

    // region ========== DEVICE SELECTION ==========

    override fun startReceiving() {
        coroutineScope.launch {
            _data.emit(Resource.Loading(message = "Searching device..."))
        }

        val filter = BluetoothLeDeviceFilter.Builder()
//            .setNamePattern(Pattern.compile("Xiaomi Smart Band 9 BBDA"))
            .build()

        val request = AssociationRequest.Builder()
            .addDeviceFilter(filter)
            .setSingleDevice(false)
            .build()

        companionDeviceManager.associate(
            request,
            object : CompanionDeviceManager.Callback() {

                override fun onAssociationPending(intentSender: IntentSender) {
                    activityContext.startIntentSenderForResult(
                        intentSender,
                        REQUEST_CODE_ASSOCIATE,
                        null,
                        0,
                        0,
                        0
                    )
                }

                override fun onDeviceFound(intentSender: IntentSender) {
                    super.onDeviceFound(intentSender)
                }

                override fun onFailure(error: CharSequence?) {
                    coroutineScope.launch {
                        _data.emit(Resource.Error(error?.toString() ?: "Association failed"))
                    }
                }
            },
            Handler(Looper.getMainLooper())
        )
    }

    // region ========== CONNECT ==========

    override fun connect(device: BluetoothDevice) {
        coroutineScope.launch {
            _data.emit(Resource.Loading(message = "Connecting..."))
        }
        Log.d("BLE", "Selected: ${device.name}, ${device.address}")

        gatt = device.connectGatt(
            appContext,
            false,
            gattCallback,
            BluetoothDevice.TRANSPORT_LE
        )
    }

    // region ========== GATT CALLBACK ==========

    private val gattCallback = object : BluetoothGattCallback() {

        override fun onConnectionStateChange(
            gatt: BluetoothGatt,
            status: Int,
            newState: Int
        ) {

            if (status != BluetoothGatt.GATT_SUCCESS) {
                handleDisconnect(gatt)
                tryReconnect()
                return
            }

            when (newState) {

                BluetoothProfile.STATE_CONNECTED -> {
                    this@WatchDataReceiveManagerImpl.gatt = gatt

                    coroutineScope.launch {
                        _data.emit(Resource.Loading(message = "Discovering services..."))
                    }

                    gatt.discoverServices()
                }

                BluetoothProfile.STATE_DISCONNECTED -> {
                    handleDisconnect(gatt)
                    tryReconnect()
                }
            }
        }

        override fun onServicesDiscovered(gatt: BluetoothGatt, status: Int) {
            coroutineScope.launch {
                _data.emit(Resource.Loading(message = "Adjusting MTU..."))
            }

            gatt.requestMtu(517)
        }

        override fun onMtuChanged(gatt: BluetoothGatt, mtu: Int, status: Int) {
            coroutineScope.launch {
                _data.emit(
                    Resource.Success(
                        WatchData(
                            steps = 0,
                            heartBeat = 0,
                            calories = 0,
                            connectionState = ConnectionState.Connected
                        )
                    )
                )
            }
        }
    }

    // region ========== RECONNECT ==========

    override fun reconnect() {
        currentAttempt = 0
        gatt?.device?.let { connect(it) }
    }

    private fun tryReconnect() {
        if (currentAttempt >= maxAttempts) {
            coroutineScope.launch {
                _data.emit(Resource.Error("Max reconnect attempts reached"))
            }
            return
        }

        currentAttempt++

        coroutineScope.launch {
            _data.emit(
                Resource.Loading(message = "Reconnecting... ($currentAttempt/$maxAttempts)")
            )
        }

        gatt?.device?.let {
            connect(it)
        }
    }

    // region ========== DISCONNECT ==========

    override fun disconnect() {
        gatt?.disconnect()
    }

    override fun closeConnection() {
        gatt?.close()
        gatt = null
    }

    private fun handleDisconnect(gatt: BluetoothGatt) {
        gatt.close()
        this.gatt = null

        coroutineScope.launch {
            _data.emit(
                Resource.Success(
                    WatchData(
                        steps = 0,
                        heartBeat = 0,
                        calories = 0,
                        connectionState = ConnectionState.Disconnected
                    )
                )
            )
        }
    }
}
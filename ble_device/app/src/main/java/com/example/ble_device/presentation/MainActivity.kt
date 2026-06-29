package com.example.ble_device.presentation

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.companion.CompanionDeviceManager
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.ble_device.di.AppServiceLocator
import com.example.ble_device.presentation.permissions.SystemBroadcastReceiver
import com.example.ble_device.ui.theme.BledeviceTheme


class MainActivity : ComponentActivity() {
    private lateinit var deviceManager: CompanionDeviceManager
    private lateinit var bluetoothAdapter: BluetoothAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        AppServiceLocator.init(application)

        deviceManager = AppServiceLocator.provideDeviceManager()
        bluetoothAdapter = AppServiceLocator.provideBluetoothAdapter()

        showBluetoothDialog()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BledeviceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        SystemBroadcastReceiver(BluetoothAdapter.ACTION_STATE_CHANGED) { intent ->
                            val action = intent?.action ?: return@SystemBroadcastReceiver
                            if (action == BluetoothAdapter.ACTION_STATE_CHANGED) {
                                showBluetoothDialog()
                            }
                        }
                    }
                }
            }
        }
    }

    private var isDialogShown = false
    private fun showBluetoothDialog() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                bluetoothPermissionLauncher.launch(Manifest.permission.BLUETOOTH_CONNECT)
                return
            }
        }

        if (bluetoothAdapter.isEnabled) {
            return
        }
        if (!isDialogShown) {
            startBluetoothForResultLauncher.launch(Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE))
            isDialogShown = true
        }
    }

    private val bluetoothPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                showBluetoothDialog()
            }
        }

    private val startBluetoothForResultLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            isDialogShown = false
            if (result.resultCode != RESULT_OK) {
                showBluetoothDialog()
            }
        }
}
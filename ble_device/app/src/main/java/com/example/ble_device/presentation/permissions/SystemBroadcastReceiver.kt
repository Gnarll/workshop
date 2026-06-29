package com.example.ble_device.presentation.permissions

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext

@Composable
fun SystemBroadcastReceiver(action: String, onSystemEvent: (intent: Intent?) -> Unit) {
    val context = LocalContext.current
    val callback by rememberUpdatedState(onSystemEvent)

    DisposableEffect(context, action) {
        val broadcast = object : BroadcastReceiver() {
            override fun onReceive(p0: Context?, intent: Intent?) {
                callback(intent)
            }
        }

        val filter = IntentFilter(action)
        context.registerReceiver(broadcast, filter)

        onDispose {
            context.unregisterReceiver(broadcast)
        }
    }
}
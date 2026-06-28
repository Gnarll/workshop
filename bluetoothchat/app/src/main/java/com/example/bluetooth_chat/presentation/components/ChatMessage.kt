package com.example.bluetooth_chat.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bluetooth_chat.domain.chat.BluetoothMessage
import com.example.bluetooth_chat.ui.theme.BluetoothchatTheme
import com.example.bluetooth_chat.ui.theme.OldRose
import com.example.bluetooth_chat.ui.theme.Vanilla

@Composable
fun ChatMessage(message: BluetoothMessage, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(
                RoundedCornerShape(
                    topStart = if (message.isFromLocalUser) 15.dp else 0.dp,
                    topEnd = 15.dp,
                    bottomEnd = 15.dp,
                    bottomStart = if (message.isFromLocalUser) 0.dp else 15.dp
                )
            )
            .background(if (message.isFromLocalUser) OldRose else Vanilla).padding(16.dp)
    ) {
        Text(text = message.senderName)
        Text(text = message.text, modifier = Modifier.widthIn(250.dp))
    }
}

@Preview
@Composable
private fun ChatMessagePreview() {
    BluetoothchatTheme {
        ChatMessage(
            message = BluetoothMessage(
                text = "Hello, my dear!",
                senderName = "Pixel 6",
                isFromLocalUser = true
            ),
        )
    }
}

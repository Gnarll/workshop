package com.example.bluetooth_chat.data.chat

import com.example.bluetooth_chat.domain.chat.BluetoothMessage

fun String.toBluetoothMessage(isFromLocalUser: Boolean): BluetoothMessage {
    val name = substringBeforeLast("#")
    val text = substringAfterLast("#")

    return BluetoothMessage(
        text = text,
        senderName = name,
        isFromLocalUser = isFromLocalUser
    )
}

fun BluetoothMessage.toByteArray(): ByteArray {
    return "${senderName}#${text}".encodeToByteArray()
}
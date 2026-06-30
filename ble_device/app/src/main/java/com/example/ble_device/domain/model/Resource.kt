package com.example.ble_device.domain.model

sealed interface Resource<out T> {
    data class Success<T : Any>(val data: T) : Resource<T>
    data class Loading<T : Any>(val data: T? = null, val message: String? = null) : Resource<T>
    data class Error(val errMessage: String) : Resource<Nothing>
}
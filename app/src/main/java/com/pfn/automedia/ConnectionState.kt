package com.pfn.automedia

import androidx.car.app.connection.CarConnection

enum class ConnectionState(val label: String) {
    UNKNOWN("Bağlantı kontrol ediliyor / bilinmiyor"),
    DISCONNECTED("Android Auto bağlı değil"),
    PROJECTED("Android Auto bağlantısı algılandı"),
    NATIVE("Android Automotive OS ortamı");

    // Connection state is not a parked-state or passenger-display permission.
    fun canLaunchPhoneYouTube(automotive: Boolean): Boolean =
        !automotive && this == DISCONNECTED

    companion object {
        fun from(type: Int?): ConnectionState = when (type) {
            CarConnection.CONNECTION_TYPE_NOT_CONNECTED -> DISCONNECTED
            CarConnection.CONNECTION_TYPE_PROJECTION -> PROJECTED
            CarConnection.CONNECTION_TYPE_NATIVE -> NATIVE
            else -> UNKNOWN
        }
    }
}

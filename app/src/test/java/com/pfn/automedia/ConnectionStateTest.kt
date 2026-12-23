package com.pfn.automedia

import androidx.car.app.connection.CarConnection
import org.junit.Assert.*
import org.junit.Test

class ConnectionStateTest {
    @Test fun mapsOfficialConnectionTypes() {
        assertEquals(ConnectionState.DISCONNECTED, ConnectionState.from(CarConnection.CONNECTION_TYPE_NOT_CONNECTED))
        assertEquals(ConnectionState.PROJECTED, ConnectionState.from(CarConnection.CONNECTION_TYPE_PROJECTION))
        assertEquals(ConnectionState.NATIVE, ConnectionState.from(CarConnection.CONNECTION_TYPE_NATIVE))
        assertEquals(ConnectionState.UNKNOWN, ConnectionState.from(null))
        assertEquals(ConnectionState.UNKNOWN, ConnectionState.from(99))
    }

    @Test fun onlyDisconnectedPhoneCanLaunchYouTube() {
        for (state in ConnectionState.entries) {
            assertEquals(state == ConnectionState.DISCONNECTED, state.canLaunchPhoneYouTube(false))
            assertFalse(state.canLaunchPhoneYouTube(true))
        }
    }
}

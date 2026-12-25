package com.github.meatcar.splitvoice

import android.media.AudioDeviceInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ClassicBluetoothOutputTest {
    @Test
    fun a2dpCanBeChosenInAManualProfileWithPhoneMicrophone() {
        val mic = Device(1, true, AudioDeviceInfo.TYPE_BUILTIN_MIC, "", "Phone mic")
        val a2dp = Device(2, false, AudioDeviceInfo.TYPE_BLUETOOTH_A2DP, "AA:BB:CC:DD:EE:FF", "Bluetooth headset")

        assertTrue(a2dp.selectable())

        val profile = Profile("classic-a2dp", "Phone mic + A2DP", listOf(mic), listOf(a2dp))
        val plan = Routing.plan("classic-a2dp", profile, listOf(mic, a2dp), emptySet())

        assertEquals(mic, plan.mic)
        assertEquals(a2dp, plan.headphones)
    }

    @Test
    fun a2dpProfileIdentityUsesBluetoothAddress() {
        val a2dp = Device(2, false, AudioDeviceInfo.TYPE_BLUETOOTH_A2DP, "AA:BB:CC:DD:EE:FF", "Bluetooth headset")
        assertEquals("out:${AudioDeviceInfo.TYPE_BLUETOOTH_A2DP}:AA:BB:CC:DD:EE:FF", a2dp.key())
    }
}

package com.viktormykhailiv.kmp.health.units

import kotlin.test.Test
import kotlin.test.assertEquals

class VolumeTest {

    @Test
    fun testVolumeConversions() {
        val volumeFromLiters = Volume.liters(1.5)
        assertEquals(1.5, volumeFromLiters.inLiters)
        assertEquals(1500.0, volumeFromLiters.inMilliliters)

        val volumeFromMilliliters = Volume.milliliters(500.0)
        assertEquals(0.5, volumeFromMilliliters.inLiters)
        assertEquals(500.0, volumeFromMilliliters.inMilliliters)

        val volumeFromOz = Volume.fluidOuncesUs(16.0)
        assertEquals(16.0, volumeFromOz.inFluidOuncesUs)
    }

    @Test
    fun testVolumeExtensionProperties() {
        val v1 = 2.0.liters
        assertEquals(2.0, v1.inLiters)

        val v2 = 750.milliliters
        assertEquals(750.0, v2.inMilliliters)

        val v3 = 8.fluidOuncesUs
        assertEquals(8.0, v3.inFluidOuncesUs)
    }

    @Test
    fun testVolumeComparisons() {
        val v1 = 1.0.liters
        val v2 = 1000.milliliters
        assertEquals(v1.inLiters, v2.inLiters, 0.001)
        assertEquals(0, v1.compareTo(v2))
    }
}

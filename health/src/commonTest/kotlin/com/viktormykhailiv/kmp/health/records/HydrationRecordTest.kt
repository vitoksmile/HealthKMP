package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.units.liters
import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.time.Instant

class HydrationRecordTest {

    private val startTime = Instant.fromEpochMilliseconds(1000)
    private val endTime = Instant.fromEpochMilliseconds(2000)
    private val metadata = Metadata.unknownRecordingMethod()

    @Test
    fun validHydrationRecord_shouldBeCreated() {
        HydrationRecord(
            startTime = startTime,
            endTime = endTime,
            volume = 0.5.liters,
            metadata = metadata,
        )
    }

    @Test
    fun hydrationRecordWithNegativeVolume_shouldFail() {
        assertFailsWith<IllegalArgumentException> {
            HydrationRecord(
                startTime = startTime,
                endTime = endTime,
                volume = (-0.5).liters,
                metadata = metadata,
            )
        }
    }

    @Test
    fun hydrationRecordWithInvalidTimeRange_shouldFail() {
        assertFailsWith<IllegalArgumentException> {
            HydrationRecord(
                startTime = endTime,
                endTime = startTime,
                volume = 0.5.liters,
                metadata = metadata,
            )
        }
    }
}

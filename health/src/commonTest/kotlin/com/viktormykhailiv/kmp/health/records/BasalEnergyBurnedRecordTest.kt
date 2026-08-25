package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.units.kilocalories
import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.time.Instant

class BasalEnergyBurnedRecordTest {

    private val startTime = Instant.fromEpochMilliseconds(1000)
    private val endTime = Instant.fromEpochMilliseconds(2000)
    private val metadata = Metadata.unknownRecordingMethod()

    @Test
    fun validBasalEnergyBurnedRecord_shouldBeCreated() {
        BasalEnergyBurnedRecord(
            startTime = startTime,
            endTime = endTime,
            energy = 1500.kilocalories,
            metadata = metadata,
        )
    }

    @Test
    fun basalEnergyBurnedRecordWithNegativeEnergy_shouldFail() {
        assertFailsWith<IllegalArgumentException> {
            BasalEnergyBurnedRecord(
                startTime = startTime,
                endTime = endTime,
                energy = (-100).kilocalories,
                metadata = metadata,
            )
        }
    }

    @Test
    fun basalEnergyBurnedRecordWithInvalidTimeRange_shouldFail() {
        assertFailsWith<IllegalArgumentException> {
            BasalEnergyBurnedRecord(
                startTime = endTime,
                endTime = startTime,
                energy = 1500.kilocalories,
                metadata = metadata,
            )
        }
    }
}

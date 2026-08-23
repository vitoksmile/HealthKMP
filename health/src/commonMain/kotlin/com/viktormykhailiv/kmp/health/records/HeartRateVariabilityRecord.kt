package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.HeartRateVariability
import com.viktormykhailiv.kmp.health.InstantaneousRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNotLess
import com.viktormykhailiv.kmp.health.requireNotMore
import kotlin.time.Instant

/**
 * Captures the user's heart rate variability (HRV) measurement.
 *
 * @param heartRateVariabilityMillis Heart rate variability in milliseconds. Validation range: 1.0-200.0.
 */
data class HeartRateVariabilityRecord(
    override val time: Instant,
    val heartRateVariabilityMillis: Double,
    override val metadata: Metadata,
) : InstantaneousRecord {

    override val dataType: HealthDataType = HeartRateVariability

    init {
        heartRateVariabilityMillis.requireNotLess(
            other = 1.0,
            name = "heartRateVariabilityMillis",
        )
        heartRateVariabilityMillis.requireNotMore(
            other = 200.0,
            name = "heartRateVariabilityMillis",
        )
    }
}

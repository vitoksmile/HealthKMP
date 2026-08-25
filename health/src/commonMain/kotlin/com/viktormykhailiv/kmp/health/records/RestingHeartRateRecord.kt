package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.RestingHeartRate
import com.viktormykhailiv.kmp.health.InstantaneousRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNotLess
import com.viktormykhailiv.kmp.health.requireNotMore
import kotlin.time.Instant

/**
 * Captures the user's resting heart rate.
 * Each record represents a single instantaneous measurement.
 *
 * @param time Time the record happened.
 * @param beatsPerMinute Heart beats per minute. Validation range: 1-300.
 */
data class RestingHeartRateRecord(
    override val time: Instant,
    val beatsPerMinute: Int,
    override val metadata: Metadata,
) : InstantaneousRecord {

    override val dataType: HealthDataType = RestingHeartRate

    init {
        beatsPerMinute.requireNotLess(other = 1, name = "beatsPerMinute")
        beatsPerMinute.requireNotMore(other = 300, name = "beatsPerMinute")
    }
}

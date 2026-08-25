package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.RespiratoryRate
import com.viktormykhailiv.kmp.health.InstantaneousRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNonNegative
import com.viktormykhailiv.kmp.health.requireNotMore
import kotlin.time.Instant

/**
 * Captures the user's respiratory rate in breaths per minute.
 *
 * @param rate Respiratory rate in breaths per minute. Validation range: 0-300.
 */
data class RespiratoryRateRecord(
    override val time: Instant,
    val rate: Double,
    override val metadata: Metadata,
) : InstantaneousRecord {

    override val dataType: HealthDataType = RespiratoryRate

    init {
        requireNonNegative(value = rate, name = "rate")
        rate.requireNotMore(other = 300.0, name = "rate")
    }
}

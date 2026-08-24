package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.OxygenSaturation
import com.viktormykhailiv.kmp.health.InstantaneousRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNonNegative
import com.viktormykhailiv.kmp.health.requireNotMore
import com.viktormykhailiv.kmp.health.units.Percentage
import com.viktormykhailiv.kmp.health.units.percent
import kotlin.time.Instant

/**
 * Captures the amount of oxygen circulating in the blood, measured as a
 * percentage of oxygen-saturated hemoglobin.
 * Each record represents a single blood oxygen saturation reading at the time of measurement.
 *
 * @param percentage Percentage of oxygen saturation. Validation range: 0-100%.
 */
data class OxygenSaturationRecord(
    override val time: Instant,
    val percentage: Percentage,
    override val metadata: Metadata,
) : InstantaneousRecord {

    override val dataType: HealthDataType = OxygenSaturation

    init {
        requireNonNegative(value = percentage.value, name = "percentage")
        percentage.requireNotMore(other = MAX_PERCENTAGE, name = "percentage")
    }

    private companion object {
        val MAX_PERCENTAGE = 100.percent
    }
}

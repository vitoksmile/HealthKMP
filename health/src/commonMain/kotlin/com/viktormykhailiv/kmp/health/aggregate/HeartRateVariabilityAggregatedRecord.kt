package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.HeartRateVariability
import kotlin.time.Instant

/**
 * Captures aggregated heart rate variability (HRV) data over a period.
 *
 * @param avg Average heart rate variability in milliseconds.
 * @param min Minimum heart rate variability in milliseconds.
 * @param max Maximum heart rate variability in milliseconds.
 */
data class HeartRateVariabilityAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val avg: Double,
    val min: Double,
    val max: Double,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = HeartRateVariability
}

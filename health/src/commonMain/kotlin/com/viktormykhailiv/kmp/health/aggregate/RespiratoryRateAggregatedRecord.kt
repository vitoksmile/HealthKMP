package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.RespiratoryRate
import kotlin.time.Instant

/**
 * Captures the aggregated user's respiratory rate.
 *
 * @param avg Average respiratory rate in breaths per minute.
 * @param min Minimum respiratory rate in breaths per minute.
 * @param max Maximum respiratory rate in breaths per minute.
 */
data class RespiratoryRateAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val avg: Double,
    val min: Double,
    val max: Double,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = RespiratoryRate
}

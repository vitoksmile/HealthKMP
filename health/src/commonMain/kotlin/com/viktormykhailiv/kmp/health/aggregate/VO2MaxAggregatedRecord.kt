package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.VO2Max
import kotlin.time.Instant

/**
 * Aggregated VO2Max record.
 *
 * @param avg Average VO2Max value in mL/(kg·min).
 * @param min Minimum VO2Max value in mL/(kg·min).
 * @param max Maximum VO2Max value in mL/(kg·min).
 */
data class VO2MaxAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val avg: Double,
    val min: Double,
    val max: Double,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = VO2Max
}

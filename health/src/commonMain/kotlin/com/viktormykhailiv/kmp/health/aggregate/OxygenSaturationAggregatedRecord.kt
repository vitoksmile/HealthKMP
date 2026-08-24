package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.OxygenSaturation
import com.viktormykhailiv.kmp.health.units.Percentage
import kotlin.time.Instant

/**
 * Captures the aggregated user's oxygen saturation percentage.
 *
 * @param avg Average oxygen saturation percentage.
 * @param min Minimum oxygen saturation percentage.
 * @param max Maximum oxygen saturation percentage.
 */
data class OxygenSaturationAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val avg: Percentage,
    val min: Percentage,
    val max: Percentage,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = OxygenSaturation
}

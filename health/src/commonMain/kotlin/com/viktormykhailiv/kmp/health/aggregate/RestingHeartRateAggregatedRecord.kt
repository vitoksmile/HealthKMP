package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.RestingHeartRate
import kotlin.time.Instant

/**
 * Captures the aggregated user's resting heart rate.
 *
 * @param avg Average resting heart rate in beats per minute.
 * @param min Minimum resting heart rate in beats per minute.
 * @param max Maximum resting heart rate in beats per minute.
 */
data class RestingHeartRateAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val avg: Long,
    val min: Long,
    val max: Long,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = RestingHeartRate
}

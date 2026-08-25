package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.Hydration
import com.viktormykhailiv.kmp.health.units.Volume
import kotlin.time.Instant

/**
 * Aggregated hydration record.
 *
 * @param totalVolume Total volume of water consumed over time.
 */
data class HydrationAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val totalVolume: Volume,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = Hydration
}

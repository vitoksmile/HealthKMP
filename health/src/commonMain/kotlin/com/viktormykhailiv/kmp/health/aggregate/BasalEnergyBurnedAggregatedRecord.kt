package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.BasalEnergyBurned
import com.viktormykhailiv.kmp.health.units.Energy
import kotlin.time.Instant

/**
 * Aggregated basal energy burned record.
 *
 * @param totalEnergyBurned Total basal energy burned over time.
 */
data class BasalEnergyBurnedAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val totalEnergyBurned: Energy,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = BasalEnergyBurned
}

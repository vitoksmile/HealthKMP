package com.viktormykhailiv.kmp.health.aggregate

import com.viktormykhailiv.kmp.health.HealthAggregatedRecord
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.Nutrition
import com.viktormykhailiv.kmp.health.units.Energy
import com.viktormykhailiv.kmp.health.units.Mass
import kotlin.time.Instant

/**
 * Aggregated nutrition record.
 */
data class NutritionAggregatedRecord(
    val startTime: Instant,
    val endTime: Instant,
    val totalEnergy: Energy? = null,
    val totalProtein: Mass? = null,
    val totalCarbohydrate: Mass? = null,
    val totalFat: Mass? = null,
) : HealthAggregatedRecord {

    override val dataType: HealthDataType = Nutrition
}

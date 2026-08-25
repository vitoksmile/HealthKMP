package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.VO2Max
import com.viktormykhailiv.kmp.health.InstantaneousRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNonNegative
import com.viktormykhailiv.kmp.health.requireNotMore
import kotlin.time.Instant

/**
 * Captures the maximal oxygen consumption rate (VO2 max) in mL/(kg·min).
 *
 * @param vo2Max VO2 max in mL/(kg·min). Validation range: 0-150.
 * @param measurementMethod Method used to measure or calculate VO2Max.
 */
data class VO2MaxRecord(
    override val time: Instant,
    val vo2Max: Double,
    val measurementMethod: MeasurementMethod = MeasurementMethod.Other,
    override val metadata: Metadata,
) : InstantaneousRecord {

    override val dataType: HealthDataType = VO2Max

    init {
        requireNonNegative(value = vo2Max, name = "vo2Max")
        vo2Max.requireNotMore(other = 150.0, name = "vo2Max")
    }

    enum class MeasurementMethod {
        Other,
        MetabolicCart,
        HeartRateRatio,
        CooperTest,
        MultistageFitnessTest,
        RockportFitnessTest,
    }
}

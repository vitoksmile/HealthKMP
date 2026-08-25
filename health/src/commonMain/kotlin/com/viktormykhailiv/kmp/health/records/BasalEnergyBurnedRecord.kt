package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.BasalEnergyBurned
import com.viktormykhailiv.kmp.health.IntervalRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNotLess
import com.viktormykhailiv.kmp.health.requireNotMore
import com.viktormykhailiv.kmp.health.units.Energy
import com.viktormykhailiv.kmp.health.units.kilocalories
import kotlin.time.Instant

/**
 * Energy burned by the user at rest (in kilocalories).
 */
data class BasalEnergyBurnedRecord(
    override val startTime: Instant,
    override val endTime: Instant,
    val energy: Energy,
    override val metadata: Metadata,
) : IntervalRecord {

    override val dataType: HealthDataType = BasalEnergyBurned

    init {
        require(startTime < endTime) { "startTime must be before endTime." }
        energy.requireNotLess(other = energy.zero(), name = "energy")
        energy.requireNotMore(other = MAX_ENERGY, name = "energy")
    }

    private companion object {
        val MAX_ENERGY = 1000_000.kilocalories
    }
}

package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.Hydration
import com.viktormykhailiv.kmp.health.IntervalRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNotLess
import com.viktormykhailiv.kmp.health.requireNotMore
import com.viktormykhailiv.kmp.health.units.Volume
import com.viktormykhailiv.kmp.health.units.liters
import kotlin.time.Instant

/**
 * Volume of liquid consumed by the user over a time interval.
 */
data class HydrationRecord(
    override val startTime: Instant,
    override val endTime: Instant,
    val volume: Volume,
    override val metadata: Metadata,
) : IntervalRecord {

    override val dataType: HealthDataType = Hydration

    init {
        require(startTime <= endTime) { "startTime must be before or equal to endTime." }
        volume.requireNotLess(other = Volume.zero(), name = "volume")
        volume.requireNotMore(other = MAX_VOLUME, name = "volume")
    }

    private companion object {
        val MAX_VOLUME = 100.liters
    }
}

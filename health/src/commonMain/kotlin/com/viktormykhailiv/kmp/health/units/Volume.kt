package com.viktormykhailiv.kmp.health.units

import kotlin.jvm.JvmName
import kotlin.jvm.JvmStatic
import kotlin.jvm.JvmSynthetic

/**
 * Represents a unit of volume. Supported units:
 * - liters - see [Volume.liters], [Double.liters]
 * - milliliters - see [Volume.milliliters], [Double.milliliters]
 * - US fluid ounces - see [Volume.fluidOuncesUs], [Double.fluidOuncesUs]
 */
data class Volume private constructor(
    private val value: Double,
    private val type: Type,
) : Comparable<Volume> {

    /** Returns volume in liters. */
    @get:JvmName("getLiters")
    val inLiters: Double
        get() = value * type.litersPerUnit

    /** Returns volume in milliliters. */
    @get:JvmName("getMilliliters")
    val inMilliliters: Double
        get() = get(type = Type.MILLILITERS)

    /** Returns volume in US fluid ounces. */
    @get:JvmName("getFluidOuncesUs")
    val inFluidOuncesUs: Double
        get() = get(type = Type.FLUID_OUNCES_US)

    private fun get(type: Type): Double =
        if (this.type == type) value else inLiters / type.litersPerUnit

    /** Returns zero [Volume] of the same [Type]. */
    internal fun zero(): Volume = ZEROS.getValue(type)

    override fun compareTo(other: Volume): Int =
        if (type == other.type) {
            value.compareTo(other.value)
        } else {
            inLiters.compareTo(other.inLiters)
        }

    override fun toString(): String = "$value ${type.name.lowercase()}"

    companion object {
        private val ZEROS = Type.entries.associateWith { Volume(value = 0.0, type = it) }

        /** Returns a zero [Volume]. */
        @JvmStatic
        fun zero(): Volume = Volume(0.0, Type.LITERS)

        /** Creates a [Volume] instance from liters. */
        @JvmStatic
        fun liters(value: Double): Volume = Volume(value, Type.LITERS)

        /** Creates a [Volume] instance from milliliters. */
        @JvmStatic
        fun milliliters(value: Double): Volume = Volume(value, Type.MILLILITERS)

        /** Creates a [Volume] instance from US fluid ounces. */
        @JvmStatic
        fun fluidOuncesUs(value: Double): Volume = Volume(value, Type.FLUID_OUNCES_US)
    }

    private enum class Type {
        LITERS {
            override val litersPerUnit: Double = 1.0
        },
        MILLILITERS {
            override val litersPerUnit: Double = 0.001
        },
        FLUID_OUNCES_US {
            override val litersPerUnit: Double = 0.0295735
        };

        abstract val litersPerUnit: Double
    }
}

/** Creates a [Volume] from liters. */
@get:JvmSynthetic
val Double.liters: Volume
    get() = Volume.liters(value = this)

/** Creates a [Volume] from liters. */
@get:JvmSynthetic
val Float.liters: Volume
    get() = toDouble().liters

/** Creates a [Volume] from liters. */
@get:JvmSynthetic
val Long.liters: Volume
    get() = toDouble().liters

/** Creates a [Volume] from liters. */
@get:JvmSynthetic
val Int.liters: Volume
    get() = toDouble().liters

/** Creates a [Volume] from milliliters. */
@get:JvmSynthetic
val Double.milliliters: Volume
    get() = Volume.milliliters(value = this)

/** Creates a [Volume] from milliliters. */
@get:JvmSynthetic
val Float.milliliters: Volume
    get() = toDouble().milliliters

/** Creates a [Volume] from milliliters. */
@get:JvmSynthetic
val Long.milliliters: Volume
    get() = toDouble().milliliters

/** Creates a [Volume] from milliliters. */
@get:JvmSynthetic
val Int.milliliters: Volume
    get() = toDouble().milliliters

/** Creates a [Volume] from US fluid ounces. */
@get:JvmSynthetic
val Double.fluidOuncesUs: Volume
    get() = Volume.fluidOuncesUs(value = this)

/** Creates a [Volume] from US fluid ounces. */
@get:JvmSynthetic
val Float.fluidOuncesUs: Volume
    get() = toDouble().fluidOuncesUs

/** Creates a [Volume] from US fluid ounces. */
@get:JvmSynthetic
val Long.fluidOuncesUs: Volume
    get() = toDouble().fluidOuncesUs

/** Creates a [Volume] from US fluid ounces. */
@get:JvmSynthetic
val Int.fluidOuncesUs: Volume
    get() = toDouble().fluidOuncesUs

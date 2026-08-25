package com.viktormykhailiv.kmp.health

/**
 * Represents different types of health data supported by the library.
 */
sealed interface HealthDataType {

    /** Active energy burned measurement. */
    data object ActiveEnergyBurned : HealthDataType

    /** Energy burned at rest (basal metabolic rate). */
    data object BasalEnergyBurned : HealthDataType

    /** Blood glucose measurement. */
    data object BloodGlucose : HealthDataType

    /** Blood pressure measurement (systolic and diastolic). */
    data object BloodPressure : HealthDataType

    /** Percentage of body fat. */
    data object BodyFat : HealthDataType

    /** Body temperature measurement. */
    data object BodyTemperature : HealthDataType

    /** Number of pedal cycles per minute during cycling. */
    data object CyclingPedalingCadence : HealthDataType

    /** Distance measurement. */
    data object Distance : HealthDataType

    /**
     * Exercise session information.
     *
     * @param activeEnergyBurned Whether to track active energy burned.
     * @param cyclingPower Whether to track cycling power.
     * @param cyclingSpeed Whether to track cycling speed.
     * @param flightsClimbed Whether to track flights climbed.
     * @param distanceWalkingRunning Whether to track walking/running distance.
     * @param runningSpeed Whether to track running speed.
     */
    data class Exercise(
        val activeEnergyBurned: Boolean = true,
        val cyclingPower: Boolean = true,
        val cyclingSpeed: Boolean = true,
        val flightsClimbed: Boolean = true,
        val distanceWalkingRunning: Boolean = true,
        val runningSpeed: Boolean = true,
    ) : HealthDataType

    /** Heart rate measurement in beats per minute. */
    data object HeartRate : HealthDataType

    /** Heart rate variability measurement in milliseconds. */
    data object HeartRateVariability : HealthDataType

    /** Height measurement. */
    data object Height : HealthDataType

    /** Volume of liquid consumed. */
    data object Hydration : HealthDataType

    /** Lean body mass measurement. */
    data object LeanBodyMass : HealthDataType

    /** Menstruation flow intensity. */
    data object MenstruationFlow : HealthDataType

    /** Menstruation period date range. */
    data object MenstruationPeriod : HealthDataType

    /** Dietary food intake. */
    data object Nutrition : HealthDataType

    /** Ovulation test result. */
    data object OvulationTest : HealthDataType

    /** Oxygen saturation percentage measurement. */
    data object OxygenSaturation : HealthDataType

    /** Power measurement (e.g., cycling power). */
    data object Power : HealthDataType

    /** Respiratory rate measurement in breaths per minute. */
    data object RespiratoryRate : HealthDataType

    /**
     * Resting heart rate measurement in beats per minute.
     *
     * Note: On Apple platforms it is read-only, HealthKit calculates it automatically
     * and writing it fails with [UnsupportedOperationException].
     */
    data object RestingHeartRate : HealthDataType

    /** Sexual activity record. */
    data object SexualActivity : HealthDataType

    /** Sleep session information. */
    data object Sleep : HealthDataType

    /** Step count record. */
    data object Steps : HealthDataType

    /** VO2Max measurement in mL/(kg·min). */
    data object VO2Max : HealthDataType

    /** Body weight measurement. */
    data object Weight : HealthDataType
}

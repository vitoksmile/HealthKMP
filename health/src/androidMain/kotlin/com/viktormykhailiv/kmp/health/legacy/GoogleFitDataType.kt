package com.viktormykhailiv.kmp.health.legacy

import com.google.android.gms.fitness.FitnessOptions
import com.google.android.gms.fitness.data.DataType
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.ActiveEnergyBurned
import com.viktormykhailiv.kmp.health.HealthDataType.BasalEnergyBurned
import com.viktormykhailiv.kmp.health.HealthDataType.BloodGlucose
import com.viktormykhailiv.kmp.health.HealthDataType.BloodPressure
import com.viktormykhailiv.kmp.health.HealthDataType.BodyFat
import com.viktormykhailiv.kmp.health.HealthDataType.BodyTemperature
import com.viktormykhailiv.kmp.health.HealthDataType.CyclingPedalingCadence
import com.viktormykhailiv.kmp.health.HealthDataType.Distance
import com.viktormykhailiv.kmp.health.HealthDataType.Exercise
import com.viktormykhailiv.kmp.health.HealthDataType.HeartRate
import com.viktormykhailiv.kmp.health.HealthDataType.HeartRateVariability
import com.viktormykhailiv.kmp.health.HealthDataType.Height
import com.viktormykhailiv.kmp.health.HealthDataType.Hydration
import com.viktormykhailiv.kmp.health.HealthDataType.LeanBodyMass
import com.viktormykhailiv.kmp.health.HealthDataType.MenstruationFlow
import com.viktormykhailiv.kmp.health.HealthDataType.MenstruationPeriod
import com.viktormykhailiv.kmp.health.HealthDataType.Nutrition
import com.viktormykhailiv.kmp.health.HealthDataType.OvulationTest
import com.viktormykhailiv.kmp.health.HealthDataType.OxygenSaturation
import com.viktormykhailiv.kmp.health.HealthDataType.Power
import com.viktormykhailiv.kmp.health.HealthDataType.RespiratoryRate
import com.viktormykhailiv.kmp.health.HealthDataType.RestingHeartRate
import com.viktormykhailiv.kmp.health.HealthDataType.SexualActivity
import com.viktormykhailiv.kmp.health.HealthDataType.Sleep
import com.viktormykhailiv.kmp.health.HealthDataType.Steps
import com.viktormykhailiv.kmp.health.HealthDataType.VO2Max
import com.viktormykhailiv.kmp.health.HealthDataType.Weight

internal fun fitnessOptions(
    readTypes: List<HealthDataType>,
    writeTypes: List<HealthDataType>,
): FitnessOptions {
    val options = FitnessOptions.builder()

    readTypes.map {
        it.toDataType(isRead = true)
    }.forEach { (type, access) ->
        options.addDataType(type, access)
    }
    writeTypes.map {
        it.toDataType(isWrite = true)
    }.forEach { (type, access) ->
        options.addDataType(type, access)
    }

    return options.build()
}

internal fun HealthDataType.toDataType(): DataType = when (this) {
    ActiveEnergyBurned -> DataType.TYPE_CALORIES_EXPENDED
    BasalEnergyBurned -> throw IllegalArgumentException("BasalEnergyBurned is not supported")
    BloodGlucose -> throw IllegalArgumentException("BloodGlucose is not supported")
    BloodPressure -> throw IllegalArgumentException("BloodPressure is not supported")
    BodyFat -> DataType.TYPE_BODY_FAT_PERCENTAGE
    BodyTemperature -> throw IllegalArgumentException("BodyTemperature is not supported")
    CyclingPedalingCadence -> throw IllegalArgumentException("PedalingCadence is not supported")
    Distance -> DataType.TYPE_DISTANCE_DELTA
    is Exercise -> throw IllegalArgumentException("Exercise is not supported")
    HeartRate -> DataType.TYPE_HEART_RATE_BPM
    HeartRateVariability -> throw IllegalArgumentException("HeartRateVariability is not supported")
    Height -> DataType.TYPE_HEIGHT
    Hydration -> throw IllegalArgumentException("Hydration is not supported")
    LeanBodyMass -> throw IllegalArgumentException("LeanBodyMass is not supported")
    MenstruationFlow -> throw IllegalArgumentException("MenstruationFlow is not supported")
    MenstruationPeriod -> throw IllegalArgumentException("MenstruationPeriod is not supported")
    Nutrition -> throw IllegalArgumentException("Nutrition is not supported")
    OvulationTest -> throw IllegalArgumentException("OvulationTest is not supported")
    OxygenSaturation -> throw IllegalArgumentException("OxygenSaturation is not supported")
    Power -> throw IllegalArgumentException("Power is not supported")
    RespiratoryRate -> throw IllegalArgumentException("RespiratoryRate is not supported")
    RestingHeartRate -> throw IllegalArgumentException("RestingHeartRate is not supported")
    SexualActivity -> throw IllegalArgumentException("SexualActivity is not supported")
    Sleep -> DataType.TYPE_SLEEP_SEGMENT
    Steps -> DataType.TYPE_STEP_COUNT_DELTA
    VO2Max -> throw IllegalArgumentException("VO2Max is not supported")
    Weight -> DataType.TYPE_WEIGHT
}

/**
 * second value => access type
 *
 * @see [FitnessOptions.ACCESS_READ], [FitnessOptions.ACCESS_WRITE]
 */
private fun HealthDataType.toDataType(
    isRead: Boolean = false,
    isWrite: Boolean = false,
): Pair<DataType, Int> {
    require(isRead != isWrite)

    return Pair(
        first = toDataType(),
        second = if (isRead) FitnessOptions.ACCESS_READ else FitnessOptions.ACCESS_WRITE,
    )
}

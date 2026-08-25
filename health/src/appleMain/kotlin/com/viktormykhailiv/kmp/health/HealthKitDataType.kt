package com.viktormykhailiv.kmp.health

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
import platform.HealthKit.HKCategoryType
import platform.HealthKit.HKCategoryTypeIdentifierMenstrualFlow
import platform.HealthKit.HKCategoryTypeIdentifierOvulationTestResult
import platform.HealthKit.HKCategoryTypeIdentifierSexualActivity
import platform.HealthKit.HKCategoryTypeIdentifierSleepAnalysis
import platform.HealthKit.HKObjectType
import platform.HealthKit.HKQuantityType
import platform.HealthKit.HKQuantityTypeIdentifierActiveEnergyBurned
import platform.HealthKit.HKQuantityTypeIdentifierBasalEnergyBurned
import platform.HealthKit.HKQuantityTypeIdentifierBloodGlucose
import platform.HealthKit.HKQuantityTypeIdentifierBloodPressureDiastolic
import platform.HealthKit.HKQuantityTypeIdentifierBloodPressureSystolic
import platform.HealthKit.HKQuantityTypeIdentifierBodyFatPercentage
import platform.HealthKit.HKQuantityTypeIdentifierBodyMass
import platform.HealthKit.HKQuantityTypeIdentifierBodyTemperature
import platform.HealthKit.HKQuantityTypeIdentifierCyclingCadence
import platform.HealthKit.HKQuantityTypeIdentifierCyclingPower
import platform.HealthKit.HKQuantityTypeIdentifierCyclingSpeed
import platform.HealthKit.HKQuantityTypeIdentifierDietaryCarbohydrates
import platform.HealthKit.HKQuantityTypeIdentifierDietaryEnergyConsumed
import platform.HealthKit.HKQuantityTypeIdentifierDietaryFatSaturated
import platform.HealthKit.HKQuantityTypeIdentifierDietaryFatTotal
import platform.HealthKit.HKQuantityTypeIdentifierDietaryFiber
import platform.HealthKit.HKQuantityTypeIdentifierDietarySodium
import platform.HealthKit.HKQuantityTypeIdentifierDietarySugar
import platform.HealthKit.HKQuantityTypeIdentifierDietaryWater
import platform.HealthKit.HKQuantityTypeIdentifierDietaryProtein
import platform.HealthKit.HKQuantityTypeIdentifierDistanceWalkingRunning
import platform.HealthKit.HKQuantityTypeIdentifierFlightsClimbed
import platform.HealthKit.HKQuantityTypeIdentifierHeartRate
import platform.HealthKit.HKQuantityTypeIdentifierHeartRateVariabilitySDNN
import platform.HealthKit.HKQuantityTypeIdentifierHeight
import platform.HealthKit.HKQuantityTypeIdentifierLeanBodyMass
import platform.HealthKit.HKQuantityTypeIdentifierOxygenSaturation
import platform.HealthKit.HKQuantityTypeIdentifierRespiratoryRate
import platform.HealthKit.HKQuantityTypeIdentifierRestingHeartRate
import platform.HealthKit.HKQuantityTypeIdentifierRunningSpeed
import platform.HealthKit.HKQuantityTypeIdentifierStepCount
import platform.HealthKit.HKQuantityTypeIdentifierVO2Max
import platform.HealthKit.HKSampleType
import platform.HealthKit.HKSeriesType

/**
 * Maps data types to HealthKit types the app may request permission to share (write).
 * [RestingHeartRate] is excluded, because HealthKit calculates it and it is read-only for apps.
 */
internal fun List<HealthDataType>.toHKShareTypes(): Set<HKSampleType> =
    filterNot { it == RestingHeartRate }
        .flatMap { it.toHKSampleType() }
        .filterNotNull()
        .toSet()

internal fun HealthDataType.toHKSampleType(): List<HKSampleType?> = when (this) {
    ActiveEnergyBurned ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierActiveEnergyBurned))

    BasalEnergyBurned ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBasalEnergyBurned))

    BloodGlucose ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBloodGlucose))

    BloodPressure ->
        listOf(
            HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBloodPressureSystolic),
            HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBloodPressureDiastolic),
        )

    BodyFat ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBodyFatPercentage))

    BodyTemperature ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBodyTemperature))

    CyclingPedalingCadence ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierCyclingCadence))

    Distance ->
        listOf(
            HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierDistanceWalkingRunning),
        )

    is Exercise -> {
        buildList {
            add(HKSampleType.workoutType())
            add(HKSeriesType.workoutRouteType())

            fun addIf(condition: Boolean, typeIdentifier: String?) {
                if (condition) {
                    add(HKObjectType.quantityTypeForIdentifier(typeIdentifier))
                }
            }

            addIf(activeEnergyBurned, HKQuantityTypeIdentifierActiveEnergyBurned)
            addIf(cyclingPower, HKQuantityTypeIdentifierCyclingPower)
            addIf(cyclingSpeed, HKQuantityTypeIdentifierCyclingSpeed)
            addIf(flightsClimbed, HKQuantityTypeIdentifierFlightsClimbed)
            addIf(distanceWalkingRunning, HKQuantityTypeIdentifierDistanceWalkingRunning)
            addIf(runningSpeed, HKQuantityTypeIdentifierRunningSpeed)
        }
    }

    HeartRate ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierHeartRate))

    HeartRateVariability ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierHeartRateVariabilitySDNN))

    Height ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierHeight))

    Hydration ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierDietaryWater))

    LeanBodyMass ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierLeanBodyMass))

    MenstruationFlow ->
        listOf(HKCategoryType.categoryTypeForIdentifier(HKCategoryTypeIdentifierMenstrualFlow))

    MenstruationPeriod ->
        listOf(HKCategoryType.categoryTypeForIdentifier(HKCategoryTypeIdentifierMenstrualFlow))

    Nutrition ->
        listOf(
            HKQuantityTypeIdentifierDietaryEnergyConsumed,
            HKQuantityTypeIdentifierDietaryCarbohydrates,
            HKQuantityTypeIdentifierDietaryProtein,
            HKQuantityTypeIdentifierDietaryFatTotal,
            HKQuantityTypeIdentifierDietaryFatSaturated,
            HKQuantityTypeIdentifierDietaryFiber,
            HKQuantityTypeIdentifierDietarySugar,
            HKQuantityTypeIdentifierDietarySodium,
        ).map { HKQuantityType.quantityTypeForIdentifier(it) }

    OvulationTest ->
        listOf(HKCategoryType.categoryTypeForIdentifier(HKCategoryTypeIdentifierOvulationTestResult))

    OxygenSaturation ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierOxygenSaturation))

    Power ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierCyclingPower))

    RespiratoryRate ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierRespiratoryRate))

    RestingHeartRate ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierRestingHeartRate))

    SexualActivity ->
        listOf(HKCategoryType.categoryTypeForIdentifier(HKCategoryTypeIdentifierSexualActivity))

    Sleep ->
        listOf(HKCategoryType.categoryTypeForIdentifier(HKCategoryTypeIdentifierSleepAnalysis))

    Steps ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierStepCount))

    VO2Max ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierVO2Max))

    Weight ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBodyMass))
}
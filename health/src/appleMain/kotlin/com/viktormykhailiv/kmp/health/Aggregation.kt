@file:OptIn(UnsafeNumber::class)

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
import com.viktormykhailiv.kmp.health.aggregate.ActiveEnergyBurnedAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.BasalEnergyBurnedAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.BloodGlucoseAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.BloodPressureAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.BodyFatAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.BodyTemperatureAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.CyclingPedalingCadenceAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.DistanceAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.HeartRateAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.HeartRateVariabilityAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.HeightAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.HydrationAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.LeanBodyMassAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.NutritionAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.OxygenSaturationAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.PowerAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.RespiratoryRateAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.RestingHeartRateAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.SleepAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.StepsAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.VO2MaxAggregatedRecord
import com.viktormykhailiv.kmp.health.aggregate.WeightAggregatedRecord
import com.viktormykhailiv.kmp.health.records.SleepSessionRecord
import com.viktormykhailiv.kmp.health.region.TemperatureRegionalPreference
import com.viktormykhailiv.kmp.health.units.liters
import com.viktormykhailiv.kmp.health.units.watts
import kotlinx.cinterop.UnsafeNumber
import kotlin.time.Instant
import kotlinx.datetime.toKotlinInstant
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
import platform.HealthKit.HKQuantityTypeIdentifierDietaryCarbohydrates
import platform.HealthKit.HKQuantityTypeIdentifierDietaryEnergyConsumed
import platform.HealthKit.HKQuantityTypeIdentifierDietaryFatTotal
import platform.HealthKit.HKQuantityTypeIdentifierDietaryWater
import platform.HealthKit.HKQuantityTypeIdentifierDietaryProtein
import platform.HealthKit.HKQuantityTypeIdentifierDistanceWalkingRunning
import platform.HealthKit.HKQuantityTypeIdentifierHeartRate
import platform.HealthKit.HKQuantityTypeIdentifierHeartRateVariabilitySDNN
import platform.HealthKit.HKQuantityTypeIdentifierRestingHeartRate
import platform.HealthKit.HKQuantityTypeIdentifierHeight
import platform.HealthKit.HKQuantityTypeIdentifierLeanBodyMass
import platform.HealthKit.HKQuantityTypeIdentifierOxygenSaturation
import platform.HealthKit.HKQuantityTypeIdentifierRespiratoryRate
import platform.HealthKit.HKQuantityTypeIdentifierStepCount
import platform.HealthKit.HKQuantityTypeIdentifierVO2Max
import platform.HealthKit.HKStatistics
import platform.HealthKit.HKUnit
import platform.HealthKit.literUnit
import platform.HealthKit.HKStatisticsOptionCumulativeSum
import platform.HealthKit.HKStatisticsOptionDiscreteAverage
import platform.HealthKit.HKStatisticsOptionDiscreteMax
import platform.HealthKit.HKStatisticsOptionDiscreteMin
import platform.HealthKit.HKStatisticsOptions
import kotlin.time.Duration.Companion.seconds

internal fun HealthDataType.toHKQuantityType(): List<HKQuantityType?> = when (this) {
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
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierDistanceWalkingRunning))

    is Exercise ->
        throw IllegalArgumentException("Exercise is not supported for aggregation")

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
        throw IllegalArgumentException("MenstruationFlow is not supported for aggregation")

    MenstruationPeriod ->
        throw IllegalArgumentException("MenstruationPeriod is not supported for aggregation")

    Nutrition ->
        listOf(
            HKQuantityTypeIdentifierDietaryEnergyConsumed,
            HKQuantityTypeIdentifierDietaryCarbohydrates,
            HKQuantityTypeIdentifierDietaryProtein,
            HKQuantityTypeIdentifierDietaryFatTotal,
        ).map { HKQuantityType.quantityTypeForIdentifier(it) }

    OvulationTest ->
        throw IllegalArgumentException("OvulationTest is not supported for aggregation")

    OxygenSaturation ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierOxygenSaturation))

    Power ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierCyclingPower))

    RespiratoryRate ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierRespiratoryRate))

    RestingHeartRate ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierRestingHeartRate))

    SexualActivity ->
        throw IllegalArgumentException("SexualActivity is not supported for aggregation")

    Sleep ->
        throw IllegalArgumentException("Sleep is not supported for aggregation")

    Steps ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierStepCount))

    VO2Max ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierVO2Max))

    Weight ->
        listOf(HKQuantityType.quantityTypeForIdentifier(HKQuantityTypeIdentifierBodyMass))
}

/**
 * Note: following `AggregateMetric` must be aligned with [toHealthAggregatedRecord].
 */
internal fun HealthDataType.toHKStatisticOptions(): HKStatisticsOptions = when (this) {
    ActiveEnergyBurned ->
        HKStatisticsOptionCumulativeSum

    BasalEnergyBurned ->
        HKStatisticsOptionCumulativeSum

    BloodGlucose ->
        discreteStatisticsOptions()

    BloodPressure ->
        discreteStatisticsOptions()

    BodyFat ->
        discreteStatisticsOptions()

    BodyTemperature ->
        discreteStatisticsOptions()

    CyclingPedalingCadence ->
        discreteStatisticsOptions()

    Distance ->
        HKStatisticsOptionCumulativeSum

    is Exercise ->
        discreteStatisticsOptions()

    HeartRate ->
        discreteStatisticsOptions()

    HeartRateVariability ->
        discreteStatisticsOptions()

    Height ->
        discreteStatisticsOptions()

    Hydration ->
        HKStatisticsOptionCumulativeSum

    LeanBodyMass ->
        discreteStatisticsOptions()

    MenstruationFlow ->
        throw IllegalArgumentException("MenstruationFlow is not supported for aggregation")

    MenstruationPeriod ->
        throw IllegalArgumentException("MenstruationPeriod is not supported for aggregation")

    Nutrition ->
        HKStatisticsOptionCumulativeSum

    OvulationTest ->
        throw IllegalArgumentException("OvulationTest is not supported for aggregation")

    OxygenSaturation ->
        discreteStatisticsOptions()

    Power ->
        discreteStatisticsOptions()

    RespiratoryRate ->
        discreteStatisticsOptions()

    RestingHeartRate ->
        discreteStatisticsOptions()

    SexualActivity ->
        throw IllegalArgumentException("SexualActivity is not supported for aggregation")

    Sleep ->
        throw IllegalArgumentException("Sleep is not supported for aggregation")

    Steps ->
        HKStatisticsOptionCumulativeSum

    VO2Max ->
        discreteStatisticsOptions()

    Weight ->
        discreteStatisticsOptions()
}

private fun discreteStatisticsOptions(): HKStatisticsOptions {
    return HKStatisticsOptionDiscreteAverage or HKStatisticsOptionDiscreteMin or HKStatisticsOptionDiscreteMax
}

/**
 * Note: following `AggregateMetric` must be aligned with [toHKStatisticOptions].
 */
internal suspend fun List<HKStatistics>.toHealthAggregatedRecord(
    temperaturePreference: suspend () -> TemperatureRegionalPreference,
): HealthAggregatedRecord? {
    val record = first()
    return when (record.quantityType.identifier) {
        HKQuantityTypeIdentifierActiveEnergyBurned -> {
            ActiveEnergyBurnedAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                energy = record.sumQuantity().energyValue,
            )
        }

        HKQuantityTypeIdentifierBasalEnergyBurned -> {
            BasalEnergyBurnedAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                totalEnergyBurned = record.sumQuantity()?.energyValue ?: com.viktormykhailiv.kmp.health.units.Energy.kilocalories(0.0),
            )
        }

        HKQuantityTypeIdentifierBloodGlucose -> {
            BloodGlucoseAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().bloodGlucoseValue,
                min = record.minimumQuantity().bloodGlucoseValue,
                max = record.maximumQuantity().bloodGlucoseValue,
            )
        }

        HKQuantityTypeIdentifierBloodPressureSystolic,
        HKQuantityTypeIdentifierBloodPressureDiastolic -> {
            val systolic =
                firstOrNull { it.quantityType.identifier == HKQuantityTypeIdentifierBloodPressureSystolic }
            val diastolic =
                firstOrNull { it.quantityType.identifier == HKQuantityTypeIdentifierBloodPressureDiastolic }

            if (systolic == null || diastolic == null) return null

            BloodPressureAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                systolic = BloodPressureAggregatedRecord.AggregatedRecord(
                    avg = systolic.averageQuantity().bloodPressureValue,
                    min = systolic.minimumQuantity().bloodPressureValue,
                    max = systolic.maximumQuantity().bloodPressureValue,
                ),
                diastolic = BloodPressureAggregatedRecord.AggregatedRecord(
                    avg = diastolic.averageQuantity().bloodPressureValue,
                    min = diastolic.minimumQuantity().bloodPressureValue,
                    max = diastolic.maximumQuantity().bloodPressureValue,
                ),
            )
        }

        HKQuantityTypeIdentifierBodyFatPercentage -> {
            BodyFatAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().percentValue,
                min = record.minimumQuantity().percentValue,
                max = record.maximumQuantity().percentValue,
            )
        }

        HKQuantityTypeIdentifierBodyTemperature -> {
            BodyTemperatureAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().bodyTemperatureValue.preferred(temperaturePreference()),
                min = record.minimumQuantity().bodyTemperatureValue.preferred(temperaturePreference()),
                max = record.maximumQuantity().bodyTemperatureValue.preferred(temperaturePreference()),
            )
        }

        HKQuantityTypeIdentifierCyclingCadence -> {
            CyclingPedalingCadenceAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().rpmValue,
                min = record.minimumQuantity().rpmValue,
                max = record.maximumQuantity().rpmValue,
            )
        }

        HKQuantityTypeIdentifierDistanceWalkingRunning -> {
            DistanceAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                distance = record.sumQuantity().lengthValue,
            )
        }

        HKQuantityTypeIdentifierHeartRate -> {
            HeartRateAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().heartRateValue,
                min = record.minimumQuantity().heartRateValue,
                max = record.maximumQuantity().heartRateValue,
            )
        }

        HKQuantityTypeIdentifierHeartRateVariabilitySDNN -> {
            HeartRateVariabilityAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().heartRateVariabilityValue,
                min = record.minimumQuantity().heartRateVariabilityValue,
                max = record.maximumQuantity().heartRateVariabilityValue,
            )
        }

        HKQuantityTypeIdentifierHeight -> {
            HeightAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().heightValue,
                min = record.minimumQuantity().heightValue,
                max = record.maximumQuantity().heightValue,
            )
        }

        HKQuantityTypeIdentifierDietaryWater -> {
            HydrationAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                totalVolume = record.sumQuantity()?.doubleValueForUnit(HKUnit.literUnit())?.liters ?: com.viktormykhailiv.kmp.health.units.Volume.zero(),
            )
        }

        HKQuantityTypeIdentifierLeanBodyMass -> {
            LeanBodyMassAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().massValue,
                min = record.minimumQuantity().massValue,
                max = record.maximumQuantity().massValue,
            )
        }

        HKQuantityTypeIdentifierDietaryEnergyConsumed,
        HKQuantityTypeIdentifierDietaryCarbohydrates,
        HKQuantityTypeIdentifierDietaryProtein,
        HKQuantityTypeIdentifierDietaryFatTotal -> {
            NutritionAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                totalEnergy = firstOrNull { it.quantityType.identifier == HKQuantityTypeIdentifierDietaryEnergyConsumed }?.sumQuantity()?.energyValue,
                totalCarbohydrate = firstOrNull { it.quantityType.identifier == HKQuantityTypeIdentifierDietaryCarbohydrates }?.sumQuantity()?.massValue,
                totalProtein = firstOrNull { it.quantityType.identifier == HKQuantityTypeIdentifierDietaryProtein }?.sumQuantity()?.massValue,
                totalFat = firstOrNull { it.quantityType.identifier == HKQuantityTypeIdentifierDietaryFatTotal }?.sumQuantity()?.massValue,
            )
        }

        HKQuantityTypeIdentifierOxygenSaturation -> {
            OxygenSaturationAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().percentValue,
                min = record.minimumQuantity().percentValue,
                max = record.maximumQuantity().percentValue,
            )
        }

        HKQuantityTypeIdentifierCyclingPower -> {
            PowerAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().wattValue.watts,
                min = record.minimumQuantity().wattValue.watts,
                max = record.maximumQuantity().wattValue.watts,
            )
        }

        HKQuantityTypeIdentifierRespiratoryRate -> {
            RespiratoryRateAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().respiratoryRateValue,
                min = record.minimumQuantity().respiratoryRateValue,
                max = record.maximumQuantity().respiratoryRateValue,
            )
        }

        HKQuantityTypeIdentifierRestingHeartRate -> {
            RestingHeartRateAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().heartRateValue,
                min = record.minimumQuantity().heartRateValue,
                max = record.maximumQuantity().heartRateValue,
            )
        }

        HKQuantityTypeIdentifierStepCount -> {
            StepsAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                count = record.sumQuantity().stepsValue,
            )
        }

        HKQuantityTypeIdentifierVO2Max -> {
            VO2MaxAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().vo2MaxUnitValue,
                min = record.minimumQuantity().vo2MaxUnitValue,
                max = record.maximumQuantity().vo2MaxUnitValue,
            )
        }

        HKQuantityTypeIdentifierBodyMass -> {
            WeightAggregatedRecord(
                startTime = record.startDate.toKotlinInstant(),
                endTime = record.endDate.toKotlinInstant(),
                avg = record.averageQuantity().massValue,
                min = record.minimumQuantity().massValue,
                max = record.maximumQuantity().massValue,
            )
        }

        else -> null
    }
}

internal fun List<SleepSessionRecord>.aggregate(
    startTime: Instant,
    endTime: Instant,
): HealthAggregatedRecord {
    if (isEmpty()) {
        return SleepAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            totalDuration = 0.seconds,
        )
    }

    return SleepAggregatedRecord(
        startTime = startTime,
        endTime = endTime,
        totalDuration = sumOf { it.duration.inWholeSeconds }.seconds,
    )
}

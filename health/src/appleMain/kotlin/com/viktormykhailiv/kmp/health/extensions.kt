@file:Suppress("unused")

package com.viktormykhailiv.kmp.health

import com.viktormykhailiv.kmp.health.HealthDataType.ActiveEnergyBurned
import com.viktormykhailiv.kmp.health.HealthDataType.BasalEnergyBurned
import com.viktormykhailiv.kmp.health.HealthDataType.BloodGlucose
import com.viktormykhailiv.kmp.health.HealthDataType.BloodPressure
import com.viktormykhailiv.kmp.health.HealthDataType.BodyFat
import com.viktormykhailiv.kmp.health.HealthDataType.BodyTemperature
import com.viktormykhailiv.kmp.health.HealthDataType.CyclingPedalingCadence
import com.viktormykhailiv.kmp.health.HealthDataType.Distance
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
import com.viktormykhailiv.kmp.health.records.BasalEnergyBurnedRecord
import com.viktormykhailiv.kmp.health.records.BloodGlucoseRecord
import com.viktormykhailiv.kmp.health.records.BloodPressureRecord
import com.viktormykhailiv.kmp.health.records.BodyFatRecord
import com.viktormykhailiv.kmp.health.records.BodyTemperatureRecord
import com.viktormykhailiv.kmp.health.records.CyclingPedalingCadenceRecord
import com.viktormykhailiv.kmp.health.records.HeartRateRecord
import com.viktormykhailiv.kmp.health.records.HeightRecord
import com.viktormykhailiv.kmp.health.records.HydrationRecord
import com.viktormykhailiv.kmp.health.records.LeanBodyMassRecord
import com.viktormykhailiv.kmp.health.records.MenstruationFlowRecord
import com.viktormykhailiv.kmp.health.records.MenstruationPeriodRecord
import com.viktormykhailiv.kmp.health.records.NutritionRecord
import com.viktormykhailiv.kmp.health.records.OvulationTestRecord
import com.viktormykhailiv.kmp.health.records.PowerRecord
import com.viktormykhailiv.kmp.health.records.RespiratoryRateRecord
import com.viktormykhailiv.kmp.health.records.RestingHeartRateRecord
import com.viktormykhailiv.kmp.health.records.SexualActivityRecord
import com.viktormykhailiv.kmp.health.records.SleepSessionRecord
import com.viktormykhailiv.kmp.health.records.VO2MaxRecord
import com.viktormykhailiv.kmp.health.records.WeightRecord
import kotlin.time.Duration
import kotlin.time.Instant
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.UnsafeNumber
import kotlinx.cinterop.convert
import kotlinx.datetime.toDateTimePeriod
import kotlinx.datetime.toKotlinInstant
import kotlinx.datetime.toNSDate
import platform.Foundation.NSDate
import platform.Foundation.NSDateComponents

/**
 * Converts the [Instant] to an instance of [NSDate].
 */
fun Instant.toNSDate(): NSDate = toNSDate()

/**
 * Converts the [NSDate] to the corresponding [Instant].
 */
fun NSDate.toKotlinInstant(): Instant = toKotlinInstant()

/**
 * Converts the [Duration] to an instance of [NSDateComponents].
 */
@OptIn(UnsafeNumber::class, ExperimentalForeignApi::class)
fun Duration.toNSDateComponents(): NSDateComponents {
    val dateTime = toDateTimePeriod()
    return NSDateComponents().apply {
        year = dateTime.years.convert()
        month = dateTime.months.convert()
        day = dateTime.days.convert()
        hour = dateTime.hours.convert()
        minute = dateTime.minutes.convert()
        second = dateTime.seconds.convert()
        nanosecond = dateTime.nanoseconds.convert()
    }
}

// region Read extensions
@Throws(Throwable::class)
suspend fun SwiftHealthManager.readBasalEnergyBurned(
    startTime: NSDate,
    endTime: NSDate,
): List<BasalEnergyBurnedRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = BasalEnergyBurned,
    ).filterIsInstance<BasalEnergyBurnedRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readBloodGlucose(
    startTime: NSDate,
    endTime: NSDate,
): List<BloodGlucoseRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = BloodGlucose,
    ).filterIsInstance<BloodGlucoseRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readBloodPressure(
    startTime: NSDate,
    endTime: NSDate,
): List<BloodPressureRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = BloodPressure,
    ).filterIsInstance<BloodPressureRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readBodyFat(
    startTime: NSDate,
    endTime: NSDate,
): List<BodyFatRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = BodyFat,
    ).filterIsInstance<BodyFatRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readBodyTemperature(
    startTime: NSDate,
    endTime: NSDate,
): List<BodyTemperatureRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = BodyTemperature,
    ).filterIsInstance<BodyTemperatureRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readCyclingPedalingCadence(
    startTime: NSDate,
    endTime: NSDate,
): List<CyclingPedalingCadenceRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = CyclingPedalingCadence,
    ).filterIsInstance<CyclingPedalingCadenceRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readHeartRate(
    startTime: NSDate,
    endTime: NSDate,
): List<HeartRateRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = HeartRate,
    ).filterIsInstance<HeartRateRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readHeight(
    startTime: NSDate,
    endTime: NSDate,
): List<HeightRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = Height,
    ).filterIsInstance<HeightRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readHydration(
    startTime: NSDate,
    endTime: NSDate,
): List<HydrationRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = Hydration,
    ).filterIsInstance<HydrationRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readLeanBodyMass(
    startTime: NSDate,
    endTime: NSDate,
): List<LeanBodyMassRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = LeanBodyMass,
    ).filterIsInstance<LeanBodyMassRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readMenstruationFlow(
    startTime: NSDate,
    endTime: NSDate,
): List<MenstruationFlowRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = MenstruationFlow,
    ).filterIsInstance<MenstruationFlowRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readMenstruationPeriod(
    startTime: NSDate,
    endTime: NSDate,
): List<MenstruationPeriodRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = MenstruationPeriod,
    ).filterIsInstance<MenstruationPeriodRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readNutrition(
    startTime: NSDate,
    endTime: NSDate,
): List<NutritionRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = Nutrition,
    ).filterIsInstance<NutritionRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readOvulationTest(
    startTime: NSDate,
    endTime: NSDate,
): List<OvulationTestRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = OvulationTest,
    ).filterIsInstance<OvulationTestRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readPower(
    startTime: NSDate,
    endTime: NSDate,
): List<PowerRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = Power,
    ).filterIsInstance<PowerRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readRespiratoryRate(
    startTime: NSDate,
    endTime: NSDate,
): List<RespiratoryRateRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = RespiratoryRate,
    ).filterIsInstance<RespiratoryRateRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readRestingHeartRate(
    startTime: NSDate,
    endTime: NSDate,
): List<RestingHeartRateRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = RestingHeartRate,
    ).filterIsInstance<RestingHeartRateRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readSexualActivity(
    startTime: NSDate,
    endTime: NSDate,
): List<SexualActivityRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = SexualActivity,
    ).filterIsInstance<SexualActivityRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readSleep(
    startTime: NSDate,
    endTime: NSDate,
): List<SleepSessionRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = Sleep,
    ).filterIsInstance<SleepSessionRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readVO2Max(
    startTime: NSDate,
    endTime: NSDate,
): List<VO2MaxRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = VO2Max,
    ).filterIsInstance<VO2MaxRecord>()

@Throws(Throwable::class)
suspend fun SwiftHealthManager.readWeight(
    startTime: NSDate,
    endTime: NSDate,
): List<WeightRecord> =
    readData(
        startTime = startTime,
        endTime = endTime,
        type = Weight,
    ).filterIsInstance<WeightRecord>()
// endregion

// region Aggregate extensions
@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateBasalEnergyBurned(
    startTime: NSDate,
    endTime: NSDate,
): BasalEnergyBurnedAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = BasalEnergyBurned,
    ) as BasalEnergyBurnedAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateBloodGlucose(
    startTime: NSDate,
    endTime: NSDate,
): BloodGlucoseAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = BloodGlucose,
    ) as BloodGlucoseAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateBloodPressure(
    startTime: NSDate,
    endTime: NSDate,
): BloodPressureAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = BloodPressure,
    ) as BloodPressureAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateBodyFat(
    startTime: NSDate,
    endTime: NSDate,
): BodyFatAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = BodyFat,
    ) as BodyFatAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateBodyTemperature(
    startTime: NSDate,
    endTime: NSDate,
): BodyTemperatureAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = BodyTemperature,
    ) as BodyTemperatureAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateCyclingPedalingCadence(
    startTime: NSDate,
    endTime: NSDate,
): CyclingPedalingCadenceAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = CyclingPedalingCadence,
    ) as CyclingPedalingCadenceAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateHeartRate(
    startTime: NSDate,
    endTime: NSDate,
): HeartRateAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = HeartRate,
    ) as HeartRateAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateHeartRateVariability(
    startTime: NSDate,
    endTime: NSDate,
): HeartRateVariabilityAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = HeartRateVariability,
    ) as HeartRateVariabilityAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateHeight(
    startTime: NSDate,
    endTime: NSDate,
): HeightAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = Height,
    ) as HeightAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateHydration(
    startTime: NSDate,
    endTime: NSDate,
): HydrationAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = Hydration,
    ) as HydrationAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateLeanBodyMass(
    startTime: NSDate,
    endTime: NSDate,
): LeanBodyMassAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = LeanBodyMass,
    ) as LeanBodyMassAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateNutrition(
    startTime: NSDate,
    endTime: NSDate,
): NutritionAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = Nutrition,
    ) as NutritionAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateOxygenSaturation(
    startTime: NSDate,
    endTime: NSDate,
): OxygenSaturationAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = OxygenSaturation,
    ) as OxygenSaturationAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregatePower(
    startTime: NSDate,
    endTime: NSDate,
): PowerAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = Power,
    ) as PowerAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateRespiratoryRate(
    startTime: NSDate,
    endTime: NSDate,
): RespiratoryRateAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = RespiratoryRate,
    ) as RespiratoryRateAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateRestingHeartRate(
    startTime: NSDate,
    endTime: NSDate,
): RestingHeartRateAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = RestingHeartRate,
    ) as RestingHeartRateAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateSleep(
    startTime: NSDate,
    endTime: NSDate,
): SleepAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = Sleep,
    ) as SleepAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateVO2Max(
    startTime: NSDate,
    endTime: NSDate,
): VO2MaxAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = VO2Max,
    ) as VO2MaxAggregatedRecord

@Throws(Throwable::class)
suspend fun SwiftHealthManager.aggregateWeight(
    startTime: NSDate,
    endTime: NSDate,
): WeightAggregatedRecord =
    aggregate(
        startTime = startTime,
        endTime = endTime,
        type = Weight,
    ) as WeightAggregatedRecord
// endregion

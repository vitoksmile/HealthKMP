package com.viktormykhailiv.kmp.health

import androidx.health.connect.client.aggregate.AggregateMetric
import androidx.health.connect.client.aggregate.AggregationResult
import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord
import androidx.health.connect.client.records.BloodPressureRecord
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord
import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.HeightRecord
import androidx.health.connect.client.records.HydrationRecord as HCHydrationRecord
import androidx.health.connect.client.records.NutritionRecord as HCNutritionRecord
import androidx.health.connect.client.records.PowerRecord
import androidx.health.connect.client.records.RespiratoryRateRecord
import androidx.health.connect.client.records.RestingHeartRateRecord
import androidx.health.connect.client.records.SleepSessionRecord
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.WeightRecord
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
import com.viktormykhailiv.kmp.health.units.BloodGlucose as BloodGlucoseUnit
import com.viktormykhailiv.kmp.health.units.Energy
import com.viktormykhailiv.kmp.health.units.Mass
import com.viktormykhailiv.kmp.health.units.Temperature
import com.viktormykhailiv.kmp.health.units.Volume
import com.viktormykhailiv.kmp.health.units.kilocalories
import com.viktormykhailiv.kmp.health.units.kilograms
import com.viktormykhailiv.kmp.health.units.liters
import com.viktormykhailiv.kmp.health.units.meters
import com.viktormykhailiv.kmp.health.units.millimetersOfMercury
import com.viktormykhailiv.kmp.health.units.percent
import com.viktormykhailiv.kmp.health.units.watts
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Instant
import kotlin.time.toKotlinDuration

/**
 * Returns `true` if the [HealthDataType] requires custom manual aggregation.
 *
 * This is necessary because Health Connect does not support native aggregation metrics
 * (such as [AggregateMetric]) or built-in aggregation requests for certain data types
 * (e.g., [BloodGlucose], [BodyFat], [BodyTemperature], [LeanBodyMass]). For these types,
 * raw records are fetched and aggregated manually.
 */
internal val HealthDataType.isCustomAggregate: Boolean
    get() = when (this) {
        BasalEnergyBurned,
        BloodGlucose,
        BodyFat,
        BodyTemperature,
        HeartRateVariability,
        LeanBodyMass,
        OxygenSaturation,
        RespiratoryRate,
        VO2Max,
            -> true

        else -> false
    }

/**
 * Note: following `AggregateMetric` must be aligned with [toHealthAggregatedRecord].
 *
 * @throws IllegalArgumentException if `HealthDataType` can't be aggregated.
 */
internal fun HealthDataType.toAggregateMetrics(): Set<AggregateMetric<Any>> = when (this) {
    ActiveEnergyBurned ->
        setOf(ActiveCaloriesBurnedRecord.ACTIVE_CALORIES_TOTAL)

    BasalEnergyBurned ->
        throw IllegalArgumentException("Aggregated BasalEnergyBurned is not supported and must be aggregated manually")

    BloodGlucose ->
        throw IllegalArgumentException("Aggregated BloodGlucose is not supported and must be aggregated manually")

    Distance -> setOf(DistanceRecord.DISTANCE_TOTAL)

    BloodPressure ->
        setOf(
            BloodPressureRecord.SYSTOLIC_AVG,
            BloodPressureRecord.SYSTOLIC_MIN,
            BloodPressureRecord.SYSTOLIC_MAX,
            BloodPressureRecord.DIASTOLIC_AVG,
            BloodPressureRecord.DIASTOLIC_MIN,
            BloodPressureRecord.DIASTOLIC_MAX,
        )

    BodyFat ->
        throw IllegalArgumentException("Aggregated BodyFat is not supported and must be aggregated manually")

    BodyTemperature ->
        throw IllegalArgumentException("Aggregated BodyTemperature is not supported and must be aggregated manually")

    CyclingPedalingCadence ->
        setOf(
            CyclingPedalingCadenceRecord.RPM_AVG,
            CyclingPedalingCadenceRecord.RPM_MIN,
            CyclingPedalingCadenceRecord.RPM_MAX,
        )

    is Exercise ->
        throw IllegalArgumentException("Aggregated Exercise is not supported and must be aggregated manually")

    HeartRate ->
        setOf(HeartRateRecord.BPM_AVG, HeartRateRecord.BPM_MIN, HeartRateRecord.BPM_MAX)

    HeartRateVariability ->
        throw IllegalArgumentException("Aggregated HeartRateVariability is not supported and must be aggregated manually")

    Height ->
        setOf(HeightRecord.HEIGHT_AVG, HeightRecord.HEIGHT_MIN, HeightRecord.HEIGHT_MAX)

    Hydration ->
        setOf(HCHydrationRecord.VOLUME_TOTAL)

    LeanBodyMass ->
        throw IllegalArgumentException("Aggregated LeanBodyMass is not supported and must be aggregated manually")

    MenstruationFlow ->
        throw IllegalArgumentException("Aggregated MenstruationFlow is not supported and must be aggregated manually")

    MenstruationPeriod ->
        throw IllegalArgumentException("Aggregated MenstruationPeriod is not supported and must be aggregated manually")

    Nutrition ->
        setOf(
            HCNutritionRecord.ENERGY_TOTAL,
            HCNutritionRecord.PROTEIN_TOTAL,
            HCNutritionRecord.TOTAL_CARBOHYDRATE_TOTAL,
            HCNutritionRecord.TOTAL_FAT_TOTAL,
        )

    OvulationTest ->
        throw IllegalArgumentException("Aggregated OvulationTest is not supported and must be aggregated manually")

    OxygenSaturation ->
        throw IllegalArgumentException("Aggregated OxygenSaturation is not supported and must be aggregated manually")

    Power ->
        setOf(PowerRecord.POWER_AVG, PowerRecord.POWER_MIN, PowerRecord.POWER_MAX)

    RespiratoryRate ->
        throw IllegalArgumentException("Aggregated RespiratoryRate is not supported and must be aggregated manually")

    RestingHeartRate ->
        setOf(
            RestingHeartRateRecord.BPM_AVG,
            RestingHeartRateRecord.BPM_MIN,
            RestingHeartRateRecord.BPM_MAX,
        )

    SexualActivity ->
        throw IllegalArgumentException("Aggregated SexualActivity is not supported and must be aggregated manually")

    Sleep ->
        setOf(SleepSessionRecord.SLEEP_DURATION_TOTAL)

    Steps ->
        setOf(StepsRecord.COUNT_TOTAL)

    VO2Max ->
        throw IllegalArgumentException("Aggregated VO2Max is not supported and must be aggregated manually")

    Weight ->
        setOf(WeightRecord.WEIGHT_AVG, WeightRecord.WEIGHT_MIN, WeightRecord.WEIGHT_MAX)
}

/**
 * Note: following `AggregateMetric` must be aligned with [toAggregateMetrics].
 *
 * @throws IllegalArgumentException if `HealthDataType` can't be aggregated.
 */
internal fun AggregationResult.toHealthAggregatedRecord(
    startTime: Instant,
    endTime: Instant,
    type: HealthDataType,
): HealthAggregatedRecord = when (type) {
    is ActiveEnergyBurned -> {
        ActiveEnergyBurnedAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            energy = get(ActiveCaloriesBurnedRecord.ACTIVE_CALORIES_TOTAL)?.toEnergy()
                ?: 0.kilocalories,
        )
    }

    is BasalEnergyBurned ->
        throw IllegalArgumentException("Aggregated BasalEnergyBurned is not supported and must be aggregated manually")

    is BloodGlucose ->
        throw IllegalArgumentException("Aggregated BloodGlucose is not supported and must be aggregated manually")

    is BloodPressure -> {
        BloodPressureAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            systolic = BloodPressureAggregatedRecord.AggregatedRecord(
                avg = get(BloodPressureRecord.SYSTOLIC_AVG)?.toPressure()
                    ?: 0.millimetersOfMercury,
                min = get(BloodPressureRecord.SYSTOLIC_MIN)?.toPressure()
                    ?: 0.millimetersOfMercury,
                max = get(BloodPressureRecord.SYSTOLIC_MAX)?.toPressure()
                    ?: 0.millimetersOfMercury,
            ),
            diastolic = BloodPressureAggregatedRecord.AggregatedRecord(
                avg = get(BloodPressureRecord.DIASTOLIC_AVG)?.toPressure()
                    ?: 0.millimetersOfMercury,
                min = get(BloodPressureRecord.DIASTOLIC_MIN)?.toPressure()
                    ?: 0.millimetersOfMercury,
                max = get(BloodPressureRecord.DIASTOLIC_MAX)?.toPressure()
                    ?: 0.millimetersOfMercury,
            ),
        )
    }

    is BodyFat ->
        throw IllegalArgumentException("Aggregated BodyFat is not supported and must be aggregated manually")

    is BodyTemperature ->
        throw IllegalArgumentException("Aggregated BodyTemperature is not supported and must be aggregated manually")

    is CyclingPedalingCadence -> {
        CyclingPedalingCadenceAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = get(CyclingPedalingCadenceRecord.RPM_AVG) ?: 0.0,
            min = get(CyclingPedalingCadenceRecord.RPM_MIN) ?: 0.0,
            max = get(CyclingPedalingCadenceRecord.RPM_MAX) ?: 0.0,
        )
    }

    is Distance -> {
        DistanceAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            distance = get(DistanceRecord.DISTANCE_TOTAL)?.toLength() ?: 0.meters,
        )
    }

    is Exercise ->
        throw IllegalArgumentException("Aggregated Exercise is not supported and must be aggregated manually")

    is HeartRate -> {
        HeartRateAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = get(HeartRateRecord.BPM_AVG) ?: 0L,
            min = get(HeartRateRecord.BPM_MIN) ?: 0L,
            max = get(HeartRateRecord.BPM_MAX) ?: 0L,
        )
    }

    is HeartRateVariability ->
        throw IllegalArgumentException("Aggregated HeartRateVariability is not supported and must be aggregated manually")

    is Height -> {
        HeightAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = get(HeightRecord.HEIGHT_AVG)?.toLength() ?: 0.meters,
            min = get(HeightRecord.HEIGHT_MIN)?.toLength() ?: 0.meters,
            max = get(HeightRecord.HEIGHT_MAX)?.toLength() ?: 0.meters,
        )
    }

    is Hydration -> {
        HydrationAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            totalVolume = get(HCHydrationRecord.VOLUME_TOTAL)?.inLiters?.liters ?: 0.liters,
        )
    }

    is LeanBodyMass ->
        throw IllegalArgumentException("Aggregated LeanBodyMass is not supported and must be aggregated manually")

    is MenstruationFlow ->
        throw IllegalArgumentException("Aggregated MenstruationFlow is not supported and must be aggregated manually")

    is MenstruationPeriod ->
        throw IllegalArgumentException("Aggregated MenstruationPeriod is not supported and must be aggregated manually")

    is Nutrition -> {
        NutritionAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            totalEnergy = get(HCNutritionRecord.ENERGY_TOTAL)?.toEnergy(),
            totalProtein = get(HCNutritionRecord.PROTEIN_TOTAL)?.toMass(),
            totalCarbohydrate = get(HCNutritionRecord.TOTAL_CARBOHYDRATE_TOTAL)?.toMass(),
            totalFat = get(HCNutritionRecord.TOTAL_FAT_TOTAL)?.toMass(),
        )
    }

    is OvulationTest ->
        throw IllegalArgumentException("Aggregated OvulationTest is not supported and must be aggregated manually")

    is OxygenSaturation ->
        throw IllegalArgumentException("Aggregated OxygenSaturation is not supported and must be aggregated manually")

    is Power -> {
        PowerAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = get(PowerRecord.POWER_AVG)?.toPower() ?: 0.watts,
            min = get(PowerRecord.POWER_MIN)?.toPower() ?: 0.watts,
            max = get(PowerRecord.POWER_MAX)?.toPower() ?: 0.watts,
        )
    }

    is RespiratoryRate ->
        throw IllegalArgumentException("Aggregated RespiratoryRate is not supported and must be aggregated manually")

    is RestingHeartRate -> {
        RestingHeartRateAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = get(RestingHeartRateRecord.BPM_AVG) ?: 0L,
            min = get(RestingHeartRateRecord.BPM_MIN) ?: 0L,
            max = get(RestingHeartRateRecord.BPM_MAX) ?: 0L,
        )
    }

    is SexualActivity ->
        throw IllegalArgumentException("Aggregated SexualActivity is not supported and must be aggregated manually")

    is Sleep -> {
        SleepAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            totalDuration = get(SleepSessionRecord.SLEEP_DURATION_TOTAL)?.toKotlinDuration()
                ?: 0.seconds,
        )
    }

    is Steps -> {
        StepsAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            count = get(StepsRecord.COUNT_TOTAL) ?: 0L,
        )
    }

    is VO2Max ->
        throw IllegalArgumentException("Aggregated VO2Max is not supported and must be aggregated manually")

    is Weight -> {
        WeightAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = get(WeightRecord.WEIGHT_AVG)?.toMass() ?: 0.kilograms,
            min = get(WeightRecord.WEIGHT_MIN)?.toMass() ?: 0.kilograms,
            max = get(WeightRecord.WEIGHT_MAX)?.toMass() ?: 0.kilograms,
        )
    }
}

internal suspend fun HealthConnectManager.aggregateBasalEnergyBurned(
    startTime: Instant,
    endTime: Instant,
): BasalEnergyBurnedAggregatedRecord =
    readBasalEnergyBurned(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        BasalEnergyBurnedAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            totalEnergyBurned = Energy.kilocalories(
                records.sumOf { it.energy.inKilocalories }
            ),
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateBloodGlucose(
    startTime: Instant,
    endTime: Instant,
): BloodGlucoseAggregatedRecord =
    readBloodGlucose(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        BloodGlucoseAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = BloodGlucoseUnit.millimolesPerLiter(
                records.map { it.level.inMillimolesPerLiter }.average()
            ),
            min = BloodGlucoseUnit.millimolesPerLiter(
                records.minOfOrNull { it.level.inMillimolesPerLiter } ?: 0.0
            ),
            max = BloodGlucoseUnit.millimolesPerLiter(
                records.maxOfOrNull { it.level.inMillimolesPerLiter } ?: 0.0
            ),
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateBodyFat(
    startTime: Instant,
    endTime: Instant,
): BodyFatAggregatedRecord =
    readBodyFat(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        BodyFatAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = records.map { it.percentage.value }.average().percent,
            min = records.minOfOrNull { it.percentage.value }?.percent ?: 0.percent,
            max = records.maxOfOrNull { it.percentage.value }?.percent ?: 0.percent,
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateBodyTemperature(
    startTime: Instant,
    endTime: Instant,
): BodyTemperatureAggregatedRecord =
    readBodyTemperature(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        BodyTemperatureAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = Temperature.celsius(
                records.map { it.temperature.inCelsius }.average()
            ),
            min = Temperature.celsius(
                records.minOfOrNull { it.temperature.inCelsius } ?: 0.0
            ),
            max = Temperature.celsius(
                records.maxOfOrNull { it.temperature.inCelsius } ?: 0.0
            ),
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateHeartRateVariability(
    startTime: Instant,
    endTime: Instant,
): HeartRateVariabilityAggregatedRecord =
    readHeartRateVariability(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        HeartRateVariabilityAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = records.map { it.heartRateVariabilityMillis }.average(),
            min = records.minOfOrNull { it.heartRateVariabilityMillis } ?: 0.0,
            max = records.maxOfOrNull { it.heartRateVariabilityMillis } ?: 0.0,
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateLeanBodyMass(
    startTime: Instant,
    endTime: Instant,
): LeanBodyMassAggregatedRecord =
    readLeanBodyMass(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        LeanBodyMassAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = Mass.kilograms(
                records.map { it.mass.inKilograms }.average()
            ),
            min = Mass.kilograms(
                records.minOfOrNull { it.mass.inKilograms } ?: 0.0
            ),
            max = Mass.kilograms(
                records.maxOfOrNull { it.mass.inKilograms } ?: 0.0
            ),
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateOxygenSaturation(
    startTime: Instant,
    endTime: Instant,
): OxygenSaturationAggregatedRecord =
    readOxygenSaturation(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        OxygenSaturationAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = records.map { it.percentage.value }.average().percent,
            min = records.minOfOrNull { it.percentage.value }?.percent ?: 0.percent,
            max = records.maxOfOrNull { it.percentage.value }?.percent ?: 0.percent,
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateRespiratoryRate(
    startTime: Instant,
    endTime: Instant,
): RespiratoryRateAggregatedRecord =
    readRespiratoryRate(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        RespiratoryRateAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = records.map { it.rate }.average(),
            min = records.minOfOrNull { it.rate } ?: 0.0,
            max = records.maxOfOrNull { it.rate } ?: 0.0,
        )
    }.getOrThrow()

internal suspend fun HealthConnectManager.aggregateVO2Max(
    startTime: Instant,
    endTime: Instant,
): VO2MaxAggregatedRecord =
    readVO2Max(
        startTime = startTime,
        endTime = endTime,
    ).mapCatching { records ->
        VO2MaxAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            avg = records.map { it.vo2Max }.average(),
            min = records.minOfOrNull { it.vo2Max } ?: 0.0,
            max = records.maxOfOrNull { it.vo2Max } ?: 0.0,
        )
    }.getOrThrow()

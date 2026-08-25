package com.viktormykhailiv.kmp.health

import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord
import androidx.health.connect.client.records.BasalMetabolicRateRecord
import androidx.health.connect.client.records.BloodGlucoseRecord
import androidx.health.connect.client.records.BloodPressureRecord
import androidx.health.connect.client.records.BodyFatRecord
import androidx.health.connect.client.records.BodyTemperatureRecord
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord
import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord
import androidx.health.connect.client.records.HeightRecord
import androidx.health.connect.client.records.HydrationRecord as HCHydrationRecord
import androidx.health.connect.client.records.LeanBodyMassRecord
import androidx.health.connect.client.records.MenstruationFlowRecord
import androidx.health.connect.client.records.MenstruationPeriodRecord
import androidx.health.connect.client.records.NutritionRecord as HCNutritionRecord
import androidx.health.connect.client.records.OvulationTestRecord
import androidx.health.connect.client.records.OxygenSaturationRecord as HCOxygenSaturationRecord
import androidx.health.connect.client.records.PowerRecord
import androidx.health.connect.client.records.Record
import androidx.health.connect.client.records.RespiratoryRateRecord as HCRespiratoryRateRecord
import androidx.health.connect.client.records.RestingHeartRateRecord
import androidx.health.connect.client.records.SexualActivityRecord
import androidx.health.connect.client.records.SleepSessionRecord
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.Vo2MaxRecord as HCVo2MaxRecord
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
import kotlin.reflect.KClass

internal fun HealthDataType.toRecordType(): KClass<out Record> = when (this) {
    ActiveEnergyBurned -> ActiveCaloriesBurnedRecord::class

    BasalEnergyBurned -> BasalMetabolicRateRecord::class

    BloodGlucose -> BloodGlucoseRecord::class

    BloodPressure -> BloodPressureRecord::class

    BodyFat -> BodyFatRecord::class

    BodyTemperature -> BodyTemperatureRecord::class

    CyclingPedalingCadence -> CyclingPedalingCadenceRecord::class

    Distance -> DistanceRecord::class

    is Exercise -> ExerciseSessionRecord::class

    HeartRate -> HeartRateRecord::class

    HeartRateVariability -> HeartRateVariabilityRmssdRecord::class

    Height -> HeightRecord::class

    Hydration -> HCHydrationRecord::class

    LeanBodyMass -> LeanBodyMassRecord::class

    MenstruationFlow -> MenstruationFlowRecord::class

    MenstruationPeriod -> MenstruationPeriodRecord::class

    Nutrition -> HCNutritionRecord::class

    OvulationTest -> OvulationTestRecord::class

    OxygenSaturation -> HCOxygenSaturationRecord::class

    Power -> PowerRecord::class

    RespiratoryRate -> HCRespiratoryRateRecord::class

    RestingHeartRate -> RestingHeartRateRecord::class

    SexualActivity -> SexualActivityRecord::class

    Sleep -> SleepSessionRecord::class

    Steps -> StepsRecord::class

    VO2Max -> HCVo2MaxRecord::class

    Weight -> WeightRecord::class
}

/**
 * Returns permissions defined in [HealthPermission] to access [HealthDataType].
 */
internal fun HealthDataType.toHealthPermissions(
    isRead: Boolean = false,
    isWrite: Boolean = false,
): Set<String> {
    require(isRead != isWrite)

    val permissions = mutableSetOf(
        if (isRead) {
            HealthPermission.getReadPermission(toRecordType())
        } else {
            HealthPermission.getWritePermission(recordType = toRecordType())
        }
    )

    if (this is Exercise) {
        permissions.add(HealthPermission.PERMISSION_WRITE_EXERCISE_ROUTE)
    }

    return permissions
}
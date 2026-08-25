package com.viktormykhailiv.kmp.health

import android.content.Context
import android.content.Intent
import android.health.connect.HealthPermissions
import android.net.Uri
import android.os.Build
import android.os.ext.SdkExtensions
import android.provider.Settings
import androidx.core.text.util.LocalePreferences
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.HealthConnectFeatures
import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.request.AggregateGroupByDurationRequest
import androidx.health.connect.client.request.AggregateRequest
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import com.viktormykhailiv.kmp.health.HealthDataType.BasalEnergyBurned
import com.viktormykhailiv.kmp.health.HealthDataType.BloodGlucose
import com.viktormykhailiv.kmp.health.HealthDataType.BodyFat
import com.viktormykhailiv.kmp.health.HealthDataType.BodyTemperature
import com.viktormykhailiv.kmp.health.HealthDataType.HeartRateVariability
import com.viktormykhailiv.kmp.health.HealthDataType.LeanBodyMass
import com.viktormykhailiv.kmp.health.HealthDataType.OxygenSaturation
import com.viktormykhailiv.kmp.health.HealthDataType.RespiratoryRate
import com.viktormykhailiv.kmp.health.HealthDataType.VO2Max
import com.viktormykhailiv.kmp.health.region.RegionalPreferences
import com.viktormykhailiv.kmp.health.region.TemperatureRegionalPreference
import kotlinx.coroutines.CancellationException
import kotlin.time.Duration
import kotlin.time.Instant
import kotlin.time.toJavaDuration
import kotlin.time.toJavaInstant
import kotlin.time.toKotlinInstant

/**
 * Android implementation of [HealthManager] using Health Connect.
 *
 * @param context The application context.
 */
class HealthConnectManager(
    private val context: Context,
) : HealthManager {

    private val healthConnectClient by lazy { HealthConnectClient.getOrCreate(context) }

    override fun isAvailable(): Result<Boolean> = runCatching {
        val status = HealthConnectClient.getSdkStatus(context)
        status == HealthConnectClient.SDK_AVAILABLE
    }

    override suspend fun isAuthorized(
        readTypes: List<HealthDataType>,
        writeTypes: List<HealthDataType>,
    ): Result<Boolean> = runCatching {
        val grantedPermissions = healthConnectClient.permissionController.getGrantedPermissions()

        grantedPermissions.containsAll(readTypes.readPermissions) &&
                grantedPermissions.containsAll(writeTypes.writePermissions)
    }

    override suspend fun requestAuthorization(
        readTypes: List<HealthDataType>,
        writeTypes: List<HealthDataType>,
        requestReadHealthDataInBackground: Boolean,
        requestReadHealthDataHistory: Boolean,
    ): Result<Boolean> =
        isAuthorized(readTypes = readTypes, writeTypes = writeTypes)
            .flatMap { isAuthorized ->
                getRequestedOtherPermissionsKeys(
                    requestReadHealthDataInBackground = requestReadHealthDataInBackground,
                    requestReadHealthDataHistory = requestReadHealthDataHistory,
                ).map { requestedOtherPermissionsKeys ->
                    isAuthorized to requestedOtherPermissionsKeys
                }
            }
            .flatMap { (isAuthorized, requestedOtherPermissionsKeys) ->
                if (isAuthorized && requestedOtherPermissionsKeys.isEmpty()) {
                    return@flatMap Result.success(true)
                }

                requestPermissionWithActivity(
                    readPermissions = readTypes.readPermissions,
                    writePermissions = writeTypes.writePermissions,
                    otherPermission = requestedOtherPermissionsKeys,
                )
            }

    override suspend fun isRevokeAuthorizationSupported(): Result<Boolean> =
        Result.success(true)

    /**
     * Revokes all granted Health Connect permissions.
     *
     * **Note:** Revoking permissions in Health Connect triggers Android runtime permission revocation,
     * which causes process termination (process death) by the Android OS or requires the application to be
     * killed and re-opened for permission changes to fully take effect across cached IPC states.
     */
    override suspend fun revokeAuthorization(): Result<Unit> = runCatching {
        healthConnectClient.permissionController.revokeAllPermissions()
    }

    override fun openSystemHealthSettings(): Result<Unit> = runCatching {
        val intent = Intent(HealthConnectClient.ACTION_HEALTH_CONNECT_SETTINGS)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

        context.startActivity(intent)
    }.recoverCatching {
        val appSettingsIntent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

        context.startActivity(appSettingsIntent)
    }

    override suspend fun hasReadHealthDataInBackgroundPermission(): Result<Boolean> = runCatching {
        val grantedPermissions = healthConnectClient.permissionController.getGrantedPermissions()
        getReadHealthDataInBackgroundKey() in grantedPermissions
    }

    override suspend fun requestReadHealthDataInBackgroundPermission(): Result<Boolean> =
        requestAuthorization(
            readTypes = emptyList(),
            writeTypes = emptyList(),
            requestReadHealthDataInBackground = true,
            requestReadHealthDataHistory = false,
        )

    override suspend fun hasReadHealthDataHistoryPermission(): Result<Boolean> = runCatching {
        if (!isFeatureReadHealthDataHistoryAvailable()) return Result.success(true)

        val grantedPermissions = healthConnectClient.permissionController.getGrantedPermissions()
        getReadHealthDataHistoryKey() in grantedPermissions
    }

    override suspend fun requestReadHealthDataHistoryPermission(): Result<Boolean> =
        requestAuthorization(
            readTypes = emptyList(),
            writeTypes = emptyList(),
            requestReadHealthDataInBackground = false,
            requestReadHealthDataHistory = true,
        )

    override suspend fun readData(
        startTime: Instant,
        endTime: Instant,
        type: HealthDataType,
    ): Result<List<HealthRecord>> = runCatching {
        val request = ReadRecordsRequest(
            recordType = type.toRecordType(),
            timeRangeFilter = TimeRangeFilter.between(
                startTime = startTime.toJavaInstant(),
                endTime = endTime.toJavaInstant()
            ),
            ascendingOrder = false,
        )
        val response = healthConnectClient.readRecords(request)

        val temperaturePreference = { getTemperaturePreference() }

        response.records.mapNotNull { it.toHealthRecord(temperaturePreference) }
    }

    /**
     * Inserts one or more [HealthRecord]. Insertion of
     * multiple [records] is executed in a transaction - if one fails, none is inserted.
     */
    override suspend fun writeData(
        records: List<HealthRecord>,
    ): Result<Unit> = runCatching {
        val temperaturePreference = { getTemperaturePreference() }

        healthConnectClient.insertRecords(records.mapNotNull { it.toHCRecord(temperaturePreference) })
    }

    override suspend fun aggregate(
        startTime: Instant,
        endTime: Instant,
        type: HealthDataType,
    ): Result<HealthAggregatedRecord> = runCatching {
        if (type.isCustomAggregate) {
            return@runCatching aggregateCustom(
                startTime = startTime,
                endTime = endTime,
                type = type,
            )
        }

        val request = AggregateRequest(
            metrics = type.toAggregateMetrics(),
            timeRangeFilter = TimeRangeFilter.between(
                startTime = startTime.toJavaInstant(),
                endTime = endTime.toJavaInstant(),
            ),
        )
        val response = healthConnectClient.aggregate(request)

        response.toHealthAggregatedRecord(
            startTime = startTime,
            endTime = endTime,
            type = type,
        )
    }

    /**
     * Aggregates data by duration. For types requiring custom aggregation (e.g., [BloodGlucose],
     * [BodyFat], [BodyTemperature], [LeanBodyMass]), Health Connect does not support native
     * duration grouping. Thus, a single aggregate record spanning [startTime, endTime) is returned.
     */
    override suspend fun aggregateGroupByDuration(
        startTime: Instant,
        endTime: Instant,
        sliceWidth: Duration,
        type: HealthDataType,
    ): Result<List<HealthAggregatedRecord>> = runCatching {
        if (type.isCustomAggregate) {
            return@runCatching listOf(
                aggregate(
                    startTime = startTime,
                    endTime = endTime,
                    type = type,
                ).getOrThrow()
            )
        }

        val request = AggregateGroupByDurationRequest(
            metrics = type.toAggregateMetrics(),
            timeRangeFilter = TimeRangeFilter.between(
                startTime = startTime.toJavaInstant(),
                endTime = endTime.toJavaInstant(),
            ),
            timeRangeSlicer = sliceWidth.toJavaDuration(),
        )

        healthConnectClient.aggregateGroupByDuration(request)
            .map { response ->
                response
                    .result
                    .toHealthAggregatedRecord(
                        startTime = response.startTime.toKotlinInstant(),
                        endTime = response.endTime.toKotlinInstant(),
                        type = type,
                    )
            }
    }

    private suspend fun aggregateCustom(
        startTime: Instant,
        endTime: Instant,
        type: HealthDataType,
    ): HealthAggregatedRecord = when (type) {
        BasalEnergyBurned -> aggregateBasalEnergyBurned(startTime = startTime, endTime = endTime)
        BloodGlucose -> aggregateBloodGlucose(startTime = startTime, endTime = endTime)
        BodyFat -> aggregateBodyFat(startTime = startTime, endTime = endTime)
        BodyTemperature -> aggregateBodyTemperature(startTime = startTime, endTime = endTime)
        HeartRateVariability -> aggregateHeartRateVariability(startTime = startTime, endTime = endTime)
        LeanBodyMass -> aggregateLeanBodyMass(startTime = startTime, endTime = endTime)
        OxygenSaturation -> aggregateOxygenSaturation(startTime = startTime, endTime = endTime)
        RespiratoryRate -> aggregateRespiratoryRate(startTime = startTime, endTime = endTime)
        VO2Max -> aggregateVO2Max(startTime = startTime, endTime = endTime)
        else -> throw IllegalArgumentException("Unsupported custom aggregate type: $type")
    }

    override suspend fun getRegionalPreferences(): Result<RegionalPreferences> = runCatching {
        RegionalPreferences(
            temperature = getTemperaturePreference(),
        )
    }

    private fun getTemperaturePreference(): TemperatureRegionalPreference {
        return when (LocalePreferences.getTemperatureUnit()) {
            LocalePreferences.TemperatureUnit.FAHRENHEIT -> TemperatureRegionalPreference.Fahrenheit
            else -> TemperatureRegionalPreference.Celsius
        }
    }

    private suspend fun requestPermissionWithActivity(
        readPermissions: Set<String>,
        writePermissions: Set<String>,
        otherPermission: Set<String>,
    ): Result<Boolean> {
        return HealthConnectPermissionActivity.request(
            context = context,
            readPermissions = readPermissions,
            writePermissions = writePermissions,
            otherPermission = otherPermission,
        ).recoverCatching { error ->
            if (error is CancellationException) {
                false
            } else {
                throw error
            }
        }
    }

    private fun getReadHealthDataInBackgroundKey(): String {
        return if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.R &&
            SdkExtensions.getExtensionVersion(Build.VERSION_CODES.UPSIDE_DOWN_CAKE) >= 13
        ) {
            HealthPermissions.READ_HEALTH_DATA_IN_BACKGROUND
        } else {
            "android.permission.health.READ_HEALTH_DATA_IN_BACKGROUND"
        }
    }

    private fun isFeatureReadHealthDataHistoryAvailable(): Boolean {
        return healthConnectClient.features
            .getFeatureStatus(HealthConnectFeatures.FEATURE_READ_HEALTH_DATA_HISTORY) ==
                HealthConnectFeatures.FEATURE_STATUS_AVAILABLE
    }

    private fun getReadHealthDataHistoryKey(): String {
        return HealthPermission.PERMISSION_READ_HEALTH_DATA_HISTORY
    }

    private suspend fun getRequestedOtherPermissionsKeys(
        requestReadHealthDataInBackground: Boolean,
        requestReadHealthDataHistory: Boolean,
    ): Result<Set<String>> {
        val backgroundPermissionKey = when {
            !requestReadHealthDataInBackground -> Result.success(null)

            else -> hasReadHealthDataInBackgroundPermission()
                .map { if (it) null else getReadHealthDataInBackgroundKey() }
        }

        val historyPermissionKey = when {
            !requestReadHealthDataHistory -> Result.success(null)

            else -> hasReadHealthDataHistoryPermission()
                .map { if (it) null else getReadHealthDataHistoryKey() }
        }

        return runCatching {
            setOfNotNull(
                backgroundPermissionKey.getOrThrow(),
                historyPermissionKey.getOrThrow(),
            )
        }
    }
}

private val List<HealthDataType>.readPermissions: Set<String>
    get() = flatMap { it.toHealthPermissions(isRead = true) }.toSet()

private val List<HealthDataType>.writePermissions: Set<String>
    get() = flatMap { it.toHealthPermissions(isWrite = true) }.toSet()

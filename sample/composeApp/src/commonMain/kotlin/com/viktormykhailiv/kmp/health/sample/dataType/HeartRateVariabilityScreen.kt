package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.HeartRateVariabilityRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeTextFieldScreen
import kotlin.random.Random
import kotlin.time.Clock

@Composable
fun HeartRateVariabilityScreen() {
    DataTypeTextFieldScreen(
        title = "Heart rate variability, ms",
        type = HealthDataType.HeartRateVariability,
        initialValue = { Random.nextInt(20, 100).toDouble() },
        serializer = { it.toString() },
        deserializer = { it.toDoubleOrNull() ?: 0.0 },
        writer = { ms ->
            listOf(
                HeartRateVariabilityRecord(
                    time = Clock.System.now(),
                    heartRateVariabilityMillis = ms,
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        listContent = { records ->
            val average = records.map { it.heartRateVariabilityMillis }.average()
            val min = records.minOfOrNull { it.heartRateVariabilityMillis }
            val max = records.maxOfOrNull { it.heartRateVariabilityMillis }
            Text("Average $average")
            Text("Min $min")
            Text("Max $max")
        },
    )
}

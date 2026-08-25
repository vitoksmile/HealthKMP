package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.aggregate.VO2MaxAggregatedRecord
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.VO2MaxRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeTextFieldScreen
import kotlin.random.Random
import kotlin.time.Clock

@Composable
fun VO2MaxScreen() {
    DataTypeTextFieldScreen(
        title = "VO2 Max, mL/(kg·min)",
        type = HealthDataType.VO2Max,
        initialValue = { Random.nextInt(35, 60).toDouble() },
        serializer = { it.toString() },
        deserializer = { it.toDoubleOrNull() ?: 0.0 },
        writer = { vo2Max ->
            listOf(
                VO2MaxRecord(
                    time = Clock.System.now(),
                    vo2Max = vo2Max,
                    measurementMethod = VO2MaxRecord.MeasurementMethod.Other,
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        aggregatedContent = { record: VO2MaxAggregatedRecord ->
            Text("Average ${record.avg}")
            Text("Min ${record.min}")
            Text("Max ${record.max}")
        },
        groupedAggregatedContent = { records ->
            Text("Grouped Aggregate divided the aggregate data into ${records.size} slices")
            Text("A slice has an average of: ${records.sumOf { it.avg } / records.size}")
            Text("The slices have a total average of: ${records.sumOf { it.avg }}")

            Text("Min ${records.minOfOrNull { it.min }}")
            Text("Max ${records.maxOfOrNull { it.max }}")
        },
        listContent = { records ->
            val average = records.map { it.vo2Max }.average()
            val min = records.minOfOrNull { it.vo2Max }
            val max = records.maxOfOrNull { it.vo2Max }
            Text("Average $average")
            Text("Min $min")
            Text("Max $max")
        },
    )
}

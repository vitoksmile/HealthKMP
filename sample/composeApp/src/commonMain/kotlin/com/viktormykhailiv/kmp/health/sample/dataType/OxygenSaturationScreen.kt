package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.aggregate.OxygenSaturationAggregatedRecord
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.OxygenSaturationRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeTextFieldScreen
import com.viktormykhailiv.kmp.health.units.percent
import kotlin.random.Random
import kotlin.time.Clock

@Composable
fun OxygenSaturationScreen() {
    DataTypeTextFieldScreen(
        title = "Oxygen saturation",
        type = HealthDataType.OxygenSaturation,
        initialValue = { Random.nextInt(950, 1000) / 10.0 },
        serializer = { it.toString() },
        deserializer = { it.toDoubleOrNull() ?: 0.0 },
        writer = { percentage ->
            listOf(
                OxygenSaturationRecord(
                    time = Clock.System.now(),
                    percentage = percentage.percent,
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        aggregatedContent = { record: OxygenSaturationAggregatedRecord ->
            Text("Average ${record.avg}")
            Text("Min ${record.min}")
            Text("Max ${record.max}")
        },
        groupedAggregatedContent = { records ->
            Text("Grouped Aggregate divided the aggregate data into ${records.size} slices")
            Text("A slice has an average of: ${records.sumOf { it.avg.value } / records.size}%")
            Text("The slices have a total average of: ${records.sumOf { it.avg.value }}%")

            Text("Min ${records.minOfOrNull { it.min }}")
            Text("Max ${records.maxOfOrNull { it.max }}")
        },
        listContent = { records ->
            val average = records.map { it.percentage.value }
                .average()
                .percent
            val min = records.minOfOrNull { it.percentage.value }
                ?.percent
            val max = records.maxOfOrNull { it.percentage.value }
                ?.percent
            Text("Average $average")
            Text("Min $min")
            Text("Max $max")
        },
    )
}

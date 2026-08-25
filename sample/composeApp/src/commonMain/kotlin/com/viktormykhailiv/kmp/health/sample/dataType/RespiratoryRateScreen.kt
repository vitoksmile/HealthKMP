package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.aggregate.RespiratoryRateAggregatedRecord
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.RespiratoryRateRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeTextFieldScreen
import kotlin.random.Random
import kotlin.time.Clock

@Composable
fun RespiratoryRateScreen() {
    DataTypeTextFieldScreen(
        title = "Respiratory rate, breaths/min",
        type = HealthDataType.RespiratoryRate,
        initialValue = { Random.nextInt(12, 20).toDouble() },
        serializer = { it.toString() },
        deserializer = { it.toDoubleOrNull() ?: 0.0 },
        writer = { rate ->
            listOf(
                RespiratoryRateRecord(
                    time = Clock.System.now(),
                    rate = rate,
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        aggregatedContent = { record: RespiratoryRateAggregatedRecord ->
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
            val average = records.map { it.rate }.average()
            val min = records.minOfOrNull { it.rate }
            val max = records.maxOfOrNull { it.rate }
            Text("Average $average")
            Text("Min $min")
            Text("Max $max")
        },
    )
}

package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.aggregate.RestingHeartRateAggregatedRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeScreen
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.RestingHeartRateRecord
import kotlin.random.Random
import kotlin.time.Clock

@Composable
fun RestingHeartRateScreen() {
    DataTypeScreen(
        title = "Resting heart rate",
        type = HealthDataType.RestingHeartRate,
        initialValue = {},
        writer = {
            listOf(
                RestingHeartRateRecord(
                    time = Clock.System.now(),
                    beatsPerMinute = Random.nextInt(40, 120),
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        pickerContent = {},
        aggregatedContent = { record: RestingHeartRateAggregatedRecord ->
            Text("Average ${record.avg}")
            Text("Min ${record.min}")
            Text("Max ${record.max}")
        },
        groupedAggregatedContent = { records ->
            Text("Grouped Aggregate divided the aggregate data into ${records.size} slices")
            Text("A slice has an average of: ${records.sumOf { it.avg } / records.size} ")
            Text("The slices have a total average of: ${records.sumOf { it.avg }} ")

            Text("Min ${records.minOfOrNull { it.min }}")
            Text("Max ${records.maxOfOrNull { it.max }}")
        },
        listContent = { records ->
            val beats = records.map { it.beatsPerMinute }
            val average = if (beats.isEmpty()) 0.0 else beats.average()
            val min = beats.minOrNull()
            val max = beats.maxOrNull()
            Text("Average $average")
            Text("Min $min")
            Text("Max $max")
        },
    )
}

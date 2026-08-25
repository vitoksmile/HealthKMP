package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.aggregate.HydrationAggregatedRecord
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.HydrationRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeTextFieldScreen
import com.viktormykhailiv.kmp.health.units.Volume
import com.viktormykhailiv.kmp.health.units.liters
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Duration.Companion.hours

@Composable
fun HydrationScreen() {
    DataTypeTextFieldScreen(
        title = "Hydration, Liters",
        type = HealthDataType.Hydration,
        initialValue = { Random.nextInt(1, 100) / 100.0 },
        serializer = { it.toString() },
        deserializer = { it.toDoubleOrNull() ?: 0.0 },
        writer = { volume ->
            listOf(
                HydrationRecord(
                    startTime = Clock.System.now().minus(1.hours),
                    endTime = Clock.System.now(),
                    volume = Volume.liters(volume),
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        aggregatedContent = { record: HydrationAggregatedRecord ->
            Text("Total ${record.totalVolume}")
        },
        groupedAggregatedContent = { records ->
            Text("Grouped Aggregate divided the aggregate data into ${records.size} slices")
            Text("A slice has an average of: ${records.sumOf { it.totalVolume.inLiters } / records.size} liters")
            Text("The slices have a total of: ${records.sumOf { it.totalVolume.inLiters }} liters")
        },
        listContent = { records ->
            val average = records.map { it.volume.inLiters }.average().liters
            val total = records.sumOf { it.volume.inLiters }.liters
            Text("Average $average")
            Text("Total $total")
        },
    )
}

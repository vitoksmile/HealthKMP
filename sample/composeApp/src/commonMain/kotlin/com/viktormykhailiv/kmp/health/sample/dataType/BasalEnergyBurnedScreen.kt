package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.aggregate.BasalEnergyBurnedAggregatedRecord
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.BasalEnergyBurnedRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeTextFieldScreen
import com.viktormykhailiv.kmp.health.units.Energy
import com.viktormykhailiv.kmp.health.units.kilocalories
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Duration.Companion.hours

@Composable
fun BasalEnergyBurnedScreen() {
    DataTypeTextFieldScreen(
        title = "Basal Energy Burned, kcal",
        type = HealthDataType.BasalEnergyBurned,
        initialValue = { Random.nextInt(1200, 2000).toDouble() },
        serializer = { it.toString() },
        deserializer = { it.toDoubleOrNull() ?: 0.0 },
        writer = { energy ->
            listOf(
                BasalEnergyBurnedRecord(
                    startTime = Clock.System.now().minus(24.hours),
                    endTime = Clock.System.now(),
                    energy = Energy.kilocalories(energy),
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        aggregatedContent = { record: BasalEnergyBurnedAggregatedRecord ->
            Text("Total ${record.totalEnergyBurned}")
        },
        groupedAggregatedContent = { records ->
            Text("Grouped Aggregate divided the aggregate data into ${records.size} slices")
            Text("A slice has an average of: ${records.sumOf { it.totalEnergyBurned.inKilocalories } / records.size} kilocalories")
            Text("The slices have a total of: ${records.sumOf { it.totalEnergyBurned.inKilocalories }} kilocalories")
        },
        listContent = { records ->
            val average = records.map { it.energy.inKilocalories }.average().kilocalories
            val total = records.sumOf { it.energy.inKilocalories }.kilocalories
            Text("Average $average")
            Text("Total $total")
        },
    )
}

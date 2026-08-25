package com.viktormykhailiv.kmp.health.sample.dataType

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.aggregate.NutritionAggregatedRecord
import com.viktormykhailiv.kmp.health.generateManualEntryMetadata
import com.viktormykhailiv.kmp.health.records.MealType
import com.viktormykhailiv.kmp.health.records.NutritionRecord
import com.viktormykhailiv.kmp.health.sample.dataType.base.DataTypeTextFieldScreen
import com.viktormykhailiv.kmp.health.units.Energy
import com.viktormykhailiv.kmp.health.units.Mass
import com.viktormykhailiv.kmp.health.units.grams
import com.viktormykhailiv.kmp.health.units.kilocalories
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Duration.Companion.hours

@Composable
fun NutritionScreen() {
    DataTypeTextFieldScreen(
        title = "Nutrition Energy, kcal",
        type = HealthDataType.Nutrition,
        initialValue = { Random.nextInt(200, 800).toDouble() },
        serializer = { it.toString() },
        deserializer = { it.toDoubleOrNull() ?: 0.0 },
        writer = { energy ->
            listOf(
                NutritionRecord(
                    startTime = Clock.System.now().minus(1.hours),
                    endTime = Clock.System.now(),
                    mealType = MealType.Lunch,
                    name = "Sample Meal",
                    energy = Energy.kilocalories(energy),
                    totalCarbohydrate = Mass.grams(energy * 0.1),
                    protein = Mass.grams(energy * 0.05),
                    totalFat = Mass.grams(energy * 0.03),
                    metadata = generateManualEntryMetadata(),
                ),
            )
        },
        aggregatedContent = { record: NutritionAggregatedRecord ->
            Text("Total Energy: ${record.totalEnergy ?: "N/A"}")
            Text("Total Carbs: ${record.totalCarbohydrate ?: "N/A"}")
            Text("Total Protein: ${record.totalProtein ?: "N/A"}")
            Text("Total Fat: ${record.totalFat ?: "N/A"}")
        },
        groupedAggregatedContent = { records ->
            Text("Grouped Aggregate divided the aggregate data into ${records.size} slices")
        },
        listContent = { records ->
            val totalEnergy = records.mapNotNull { it.energy?.inKilocalories }.sum().kilocalories
            Text("Total Energy: $totalEnergy")
        },
    )
}

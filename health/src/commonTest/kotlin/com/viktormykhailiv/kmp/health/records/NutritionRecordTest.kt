package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.units.grams
import com.viktormykhailiv.kmp.health.units.kilocalories
import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.time.Instant

class NutritionRecordTest {

    private val startTime = Instant.fromEpochMilliseconds(1000)
    private val endTime = Instant.fromEpochMilliseconds(2000)
    private val metadata = Metadata.unknownRecordingMethod()

    @Test
    fun validNutritionRecord_shouldBeCreated() {
        NutritionRecord(
            startTime = startTime,
            endTime = endTime,
            mealType = MealType.Breakfast,
            name = "Oatmeal",
            energy = 300.kilocalories,
            totalCarbohydrate = 50.grams,
            protein = 10.grams,
            totalFat = 5.grams,
            metadata = metadata,
        )
    }

    @Test
    fun nutritionRecordWithNegativeNutrient_shouldFail() {
        assertFailsWith<IllegalArgumentException> {
            NutritionRecord(
                startTime = startTime,
                endTime = endTime,
                energy = (-100).kilocalories,
                metadata = metadata,
            )
        }
    }

    @Test
    fun nutritionRecordWithInvalidTimeRange_shouldFail() {
        assertFailsWith<IllegalArgumentException> {
            NutritionRecord(
                startTime = endTime,
                endTime = startTime,
                energy = 300.kilocalories,
                metadata = metadata,
            )
        }
    }
}

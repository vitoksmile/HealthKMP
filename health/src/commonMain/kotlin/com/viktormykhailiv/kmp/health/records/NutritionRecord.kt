package com.viktormykhailiv.kmp.health.records

import com.viktormykhailiv.kmp.health.HealthDataType
import com.viktormykhailiv.kmp.health.HealthDataType.Nutrition
import com.viktormykhailiv.kmp.health.IntervalRecord
import com.viktormykhailiv.kmp.health.records.metadata.Metadata
import com.viktormykhailiv.kmp.health.requireNotLess
import com.viktormykhailiv.kmp.health.units.Energy
import com.viktormykhailiv.kmp.health.units.Mass
import kotlin.time.Instant

/**
 * Dietary meal/food intake record.
 */
data class NutritionRecord(
    override val startTime: Instant,
    override val endTime: Instant,
    val mealType: MealType = MealType.Unknown,
    val name: String? = null,
    val energy: Energy? = null,
    val energyFromFat: Energy? = null,
    val totalFat: Mass? = null,
    val saturatedFat: Mass? = null,
    val unsaturatedFat: Mass? = null,
    val monounsaturatedFat: Mass? = null,
    val polyunsaturatedFat: Mass? = null,
    val transFat: Mass? = null,
    val protein: Mass? = null,
    val totalCarbohydrate: Mass? = null,
    val dietaryFiber: Mass? = null,
    val sugar: Mass? = null,
    val sodium: Mass? = null,
    override val metadata: Metadata,
) : IntervalRecord {

    override val dataType: HealthDataType = Nutrition

    init {
        require(startTime <= endTime) { "startTime must be before or equal to endTime." }
        energy?.requireNotLess(other = energy.zero(), name = "energy")
        energyFromFat?.requireNotLess(other = energyFromFat.zero(), name = "energyFromFat")
        totalFat?.requireNotLess(other = totalFat.zero(), name = "totalFat")
        saturatedFat?.requireNotLess(other = saturatedFat.zero(), name = "saturatedFat")
        unsaturatedFat?.requireNotLess(other = unsaturatedFat.zero(), name = "unsaturatedFat")
        monounsaturatedFat?.requireNotLess(other = monounsaturatedFat.zero(), name = "monounsaturatedFat")
        polyunsaturatedFat?.requireNotLess(other = polyunsaturatedFat.zero(), name = "polyunsaturatedFat")
        transFat?.requireNotLess(other = transFat.zero(), name = "transFat")
        protein?.requireNotLess(other = protein.zero(), name = "protein")
        totalCarbohydrate?.requireNotLess(other = totalCarbohydrate.zero(), name = "totalCarbohydrate")
        dietaryFiber?.requireNotLess(other = dietaryFiber.zero(), name = "dietaryFiber")
        sugar?.requireNotLess(other = sugar.zero(), name = "sugar")
        sodium?.requireNotLess(other = sodium.zero(), name = "sodium")
    }
}

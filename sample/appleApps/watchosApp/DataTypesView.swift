import SwiftUI

struct DataTypesView : View {
    
    let navigateToActiveEnergyBurned: () -> Void
    let navigateToBasalEnergyBurned: () -> Void
    let navigateToBloodGlucose: () -> Void
    let navigateToBloodPressure: () -> Void
    let navigateToBodyTemperature: () -> Void
    let navigateToDistance: () -> Void
    let navigateToExercise: () -> Void
    let navigateToHeartRate: () -> Void
    let navigateToHeartRateVariability: () -> Void
    let navigateToHeight: () -> Void
    let navigateToHydration: () -> Void
    let navigateToNutrition: () -> Void
    let navigateToOxygenSaturation: () -> Void
    let navigateToRespiratoryRate: () -> Void
    let navigateToRestingHeartRate: () -> Void
    let navigateToSleep: () -> Void
    let navigateToSteps: () -> Void
    let navigateToVO2Max: () -> Void
    let navigateToWeight: () -> Void
    
    var body: some View {
        Button("Active energy burned") {
            navigateToActiveEnergyBurned()
        }

        Button("Basal energy burned") {
            navigateToBasalEnergyBurned()
        }
        
        Button("Blood glucose") {
            navigateToBloodGlucose()
        }
        
        Button("Blood pressure") {
            navigateToBloodPressure()
        }
        
        Button("Body temperature") {
            navigateToBodyTemperature()
        }
        
        Button("Distance") {
            navigateToDistance()
        }
        
        Button("Exercise") {
            navigateToExercise()
        }
        
        Button("Heart rate") {
            navigateToHeartRate()
        }
        
        Button("Heart rate variability") {
            navigateToHeartRateVariability()
        }
        
        Button("Height") {
            navigateToHeight()
        }

        Button("Hydration") {
            navigateToHydration()
        }

        Button("Nutrition") {
            navigateToNutrition()
        }
        
        Button("Oxygen saturation") {
            navigateToOxygenSaturation()
        }
        
        Button("Respiratory rate") {
            navigateToRespiratoryRate()
        }
        
        Button("Resting heart rate") {
            navigateToRestingHeartRate()
        }
        
//        Button("Sleep") {
//            navigateToSleep()
//        }
        
        Button("Steps") {
            navigateToSteps()
        }
        
        Button("VO2 max") {
            navigateToVO2Max()
        }
        
        Button("Weight") {
            navigateToWeight()
        }
    }
}

#Preview {
    DataTypesView(
        navigateToActiveEnergyBurned: {},
        navigateToBasalEnergyBurned: {},
        navigateToBloodGlucose: {},
        navigateToBloodPressure: {},
        navigateToBodyTemperature: {},
        navigateToDistance: {},
        navigateToExercise: {},
        navigateToHeartRate: {},
        navigateToHeartRateVariability: {},
        navigateToHeight: {},
        navigateToHydration: {},
        navigateToNutrition: {},
        navigateToOxygenSaturation: {},
        navigateToRespiratoryRate: {},
        navigateToRestingHeartRate: {},
        navigateToSleep: {},
        navigateToSteps: {},
        navigateToVO2Max: {},
        navigateToWeight: {}
    )
}

import SwiftUI
import HealthKMP

extension EnvironmentValues {
    @Entry var healthManager: SwiftHealthManager = SwiftHealthManager(manager: HealthManagerFactory().createManager())
    
    @Entry var readTypes: [HealthDataType] = [
        HealthDataTypeActiveEnergyBurned(),
        HealthDataTypeBloodGlucose(),
        HealthDataTypeBloodPressure(),
        HealthDataTypeBodyTemperature(),
        HealthDataTypeDistance(),
        HealthDataTypeExercise(),
        HealthDataTypeHeartRate(),
        HealthDataTypeHeartRateVariability(),
        HealthDataTypeHeight(),
        HealthDataTypeOxygenSaturation(),
        HealthDataTypeRespiratoryRate(),
        HealthDataTypeRestingHeartRate(),
        HealthDataTypeSleep(),
        HealthDataTypeSteps(),
        HealthDataTypeVO2Max(),
        HealthDataTypeWeight(),
    ]
    @Entry var writeTypes: [HealthDataType] = [
        HealthDataTypeActiveEnergyBurned(),
        HealthDataTypeBloodGlucose(),
        HealthDataTypeBloodPressure(),
        HealthDataTypeBodyTemperature(),
        HealthDataTypeDistance(),
        HealthDataTypeExercise(),
        HealthDataTypeHeartRate(),
        HealthDataTypeHeartRateVariability(),
        HealthDataTypeHeight(),
        HealthDataTypeOxygenSaturation(),
        HealthDataTypeRespiratoryRate(),
        HealthDataTypeRestingHeartRate(),
        HealthDataTypeSleep(),
        HealthDataTypeSteps(),
        HealthDataTypeVO2Max(),
        HealthDataTypeWeight(),
    ]
}

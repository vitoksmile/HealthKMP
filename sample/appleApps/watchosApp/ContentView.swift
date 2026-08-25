import SwiftUI
import HealthKMP

enum Destination: Hashable {
    case activeEnergyBurned
    case basalEnergyBurned
    case bloodGlucose
    case bloodPressure
    case bodyTemperature
    case distance
    case exercise
    case heartRate
    case heartRateVariability
    case height
    case hydration
    case nutrition
    case oxygenSaturation
    case respiratoryRate
    case restingHeartRate
    case steps
    case vo2Max
    case weight
}

struct ContentView: View {
    
    @Environment(\.healthManager) private var health
    @Environment(\.readTypes) private var readTypes
    @Environment(\.writeTypes) private var writeTypes
    
    @State private var navigation = NavigationPath()
    
    @State private var isLoading: Bool = true
    @State private var isAvailable: Bool = false
    @State private var isAuthorized: Bool = false
    @State private var temperaturePreference: TemperatureRegionalPreference? = nil
    @State private var error: String? = nil
    
    var body: some View {
        NavigationStack(path: $navigation) {
            ScrollView {
                VStack(spacing: 16) {
                    Text("Hello, this is HealthKMP app for watchOS")
                    
                    if (error != nil) {
                        Text(error ?? "")
                            .foregroundColor(.red)
                    }
                    
                    if (isLoading) {
                        ProgressView()
                    } else if (!isAvailable) {
                        Text("Apple Health Kit is not supported by this device")
                            .foregroundColor(.red)
                    } else if (!isAuthorized) {
                        RequestPermissionsView(onAuthorized: {
                            isAuthorized = true
                        })
                    } else {
                        if (temperaturePreference != nil) {
                            Text("Regional temperature preference \(temperaturePreference?.name ?? "")")
                        }
                        
                        DataTypesView(
                            navigateToActiveEnergyBurned: { navigation.append(Destination.activeEnergyBurned) },
                            navigateToBasalEnergyBurned: { navigation.append(Destination.basalEnergyBurned) },
                            navigateToBloodGlucose: { navigation.append(Destination.bloodGlucose) },
                            navigateToBloodPressure: { navigation.append(Destination.bloodPressure) },
                            navigateToBodyTemperature: { navigation.append(Destination.bodyTemperature) },
                            navigateToDistance: { navigation.append(Destination.distance) },
                            navigateToExercise:  { navigation.append(Destination.exercise) },
                            navigateToHeartRate: { navigation.append(Destination.heartRate) },
                            navigateToHeartRateVariability: { navigation.append(Destination.heartRateVariability) },
                            navigateToHeight: { navigation.append(Destination.height) },
                            navigateToHydration: { navigation.append(Destination.hydration) },
                            navigateToNutrition: { navigation.append(Destination.nutrition) },
                            navigateToOxygenSaturation: { navigation.append(Destination.oxygenSaturation) },
                            navigateToRespiratoryRate: { navigation.append(Destination.respiratoryRate) },
                            navigateToRestingHeartRate: { navigation.append(Destination.restingHeartRate) },
                            navigateToSleep: {},
                            navigateToSteps: { navigation.append(Destination.steps) },
                            navigateToVO2Max: { navigation.append(Destination.vo2Max) },
                            navigateToWeight: { navigation.append(Destination.weight) }
                        )
                    }
                }
            }
            .navigationTitle("HealthKMP")
            .navigationDestination(for: Destination.self) { destination in
                switch destination {
                case .activeEnergyBurned:
                    ActiveEnergyBurnedView()
                case .basalEnergyBurned:
                    BasalEnergyBurnedView()
                case .bloodGlucose:
                    BloodGlucoseView()
                case .bloodPressure:
                    BloodPressureView()
                case .bodyTemperature:
                    BodyTemperatureView()
                case .distance:
                    DistanceView()
                case .exercise:
                    ExerciseView()
                case .heartRate:
                    HeartRateView()
                case .heartRateVariability:
                    HeartRateVariabilityView()
                case .height:
                    HeightView()
                case .hydration:
                    HydrationView()
                case .nutrition:
                    NutritionView()
                case .oxygenSaturation:
                    OxygenSaturationView()
                case .respiratoryRate:
                    RespiratoryRateView()
                case .restingHeartRate:
                    RestingHeartRateView()
                case .steps:
                    StepsView()
                case .vo2Max:
                    VO2MaxView()
                case .weight:
                    WeightView()
                }
            }
            .onAppear {
                do {
                    isAvailable = try health.isAvailable()
                } catch {
                    self.error = error.localizedDescription
                }
                Task {
                    do {
                        isAuthorized = try await health.isAuthorized(
                            readTypes: readTypes,
                            writeTypes: writeTypes,
                        ).boolValue
                    } catch {
                        self.error = error.localizedDescription
                    }
                    
                    do {
                        temperaturePreference = try await health.getRegionalPreferences().temperature
                    } catch {
                        print("Failed to read regional temperature preference \(error.localizedDescription)")
                    }
                    
                    isLoading = false
                }
            }
        }
    }
}

#Preview {
    ContentView()
}

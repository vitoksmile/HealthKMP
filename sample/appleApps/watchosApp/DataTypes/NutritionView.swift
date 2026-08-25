import SwiftUI
import HealthKMP

struct NutritionView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var energy: Double = 0.0
    @State private var readError: String? = nil
    
    @State private var isWriting: Bool = false
    @State private var inputEnergy: String = Double.random(in: 200..<800).formatted()
    @State private var writeError: String? = nil
    
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                if (isLoading) {
                    ProgressView()
                } else if (readError != nil) {
                    Text("Failed to read nutrition: \(readError ?? "")")
                        .foregroundColor(.red)
                } else {
                    Text("\(energy.formatted()) kcal for last 7 days")
                }
                
                Text("Write nutrition energy")
                    .font(.caption)
                TextField("Enter energy in kcal...", text: $inputEnergy)
                    .padding(.horizontal)
                
                if (isWriting) {
                    ProgressView()
                } else {
                    if (writeError != nil) {
                        Text("Failed to write nutrition: \(writeError ?? "")")
                            .foregroundColor(.red)
                    }
                    
                    Button("Write nutrition") {
                        writeNutrition()
                    }
                }
            }
        }
        .navigationTitle("Nutrition")
        .onAppear {
            loadNutrition()
        }
    }
    
    private func loadNutrition() {
        Task {
            isLoading = true
            do {
                let aggregated = try await health.aggregateNutrition(
                    startTime: Calendar.current.date(byAdding: .day, value: -7, to: Date.now)!,
                    endTime: Date.now
                )
                energy = aggregated.totalEnergy?.inKilocalories ?? 0.0
            } catch {
                readError = error.localizedDescription
            }
            isLoading = false
        }
    }
    
    private func writeNutrition() {
        let energyVal = Double(inputEnergy)
        if (energyVal == nil) {
            writeError = "Can't convert energy into Double"
            return
        }
        writeError = nil
        
        Task {
            isWriting = true
            do {
                try await health.writeData(records: [NutritionRecord(
                    startTime: Calendar.current.date(byAdding: .hour, value: -1, to: Date.now)!.toKotlinInstant(),
                    endTime: Date.now.toKotlinInstant(),
                    mealType: MealType.breakfast,
                    name: "Sample Meal",
                    energy: EnergyKt.kilocalories(energyVal!),
                    energyFromFat: nil,
                    totalFat: MassKt.grams(energyVal! * 0.03),
                    saturatedFat: nil,
                    unsaturatedFat: nil,
                    monounsaturatedFat: nil,
                    polyunsaturatedFat: nil,
                    transFat: nil,
                    protein: MassKt.grams(energyVal! * 0.05),
                    totalCarbohydrate: MassKt.grams(energyVal! * 0.1),
                    dietaryFiber: nil,
                    sugar: nil,
                    sodium: nil,
                    metadata: generateManualEntryMetadata()
                )])
                inputEnergy = ""
                loadNutrition()
            } catch {
                writeError = error.localizedDescription
            }
            isWriting = false
        }
    }
}

#Preview {
    NutritionView()
}

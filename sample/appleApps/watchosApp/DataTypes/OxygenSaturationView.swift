import SwiftUI
import HealthKMP

struct OxygenSaturationView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var avg: Percentage? = nil
    @State private var min: Percentage? = nil
    @State private var max: Percentage? = nil
    @State private var readError: String? = nil
    
    @State private var isWriting: Bool = false
    @State private var inputVal: String = (Double(Int.random(in: 950..<1000)) / 10.0).formatted()
    @State private var writeError: String? = nil
    
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                if (isLoading) {
                    ProgressView()
                } else if (readError != nil) {
                    Text("Failed to read oxygen saturation: \(readError ?? "")")
                        .foregroundColor(.red)
                } else {
                    VStack(alignment: .leading) {
                        Text("Oxygen saturation for last 7 days:")
                        Text("- Average \(avg?.value.formatted() ?? "")%")
                        Text("- Min \(min?.value.formatted() ?? "")%")
                        Text("- Max \(max?.value.formatted() ?? "")%")
                    }
                }
                
                Text("Write oxygen saturation")
                    .font(.caption)
                TextField("Enter oxygen saturation in %...", text: $inputVal)
                    .padding(.horizontal)
                if (isWriting) {
                    ProgressView()
                } else {
                    if (writeError != nil) {
                        Text("Failed to write oxygen saturation: \(writeError ?? "")")
                            .foregroundColor(.red)
                    }
                    
                    Button("Write oxygen saturation") {
                        writeOxygenSaturation()
                    }
                }
            }
        }
        .navigationTitle("Oxygen saturation")
        .onAppear {
            loadOxygenSaturation()
        }
    }
    
    private func loadOxygenSaturation() {
        Task {
            isLoading = true
            do {
                let aggregated = try await health.aggregate(
                    startTime: Calendar.current.date(byAdding: .day, value: -7, to: Date.now)!,
                    endTime: Date.now,
                    type: HealthDataTypeOxygenSaturation()
                )
                let aggregatedOxygenSat = aggregated as! OxygenSaturationAggregatedRecord
                avg = aggregatedOxygenSat.avg
                min = aggregatedOxygenSat.min
                max = aggregatedOxygenSat.max
            } catch {
                readError = error.localizedDescription
            }
            isLoading = false
        }
    }
    
    private func writeOxygenSaturation() {
        let val = Double(inputVal)
        if (val == nil) {
            writeError = "Can't convert into Double"
            return
        }
        writeError = nil
        
        Task {
            isWriting = true
            do {
                try await health.writeData(records: [OxygenSaturationRecord(
                    time: Date.now.toKotlinInstant(),
                    percentage: Percentage(value: val!),
                    metadata: generateManualEntryMetadata()
                )])
                inputVal = ""
                loadOxygenSaturation()
            } catch {
                writeError = error.localizedDescription
            }
            isWriting = false
        }
    }
}

#Preview {
    OxygenSaturationView()
}

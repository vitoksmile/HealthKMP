import SwiftUI
import HealthKMP

struct VO2MaxView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var vo2MaxAvg: Double = 0
    @State private var vo2MaxMin: Double = 0
    @State private var vo2MaxMax: Double = 0
    @State private var readError: String? = nil
    
    @State private var isWriting: Bool = false
    @State private var inputVO2Max: String = Double.random(in: 35..<60).formatted()
    @State private var writeError: String? = nil
    
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                if (isLoading) {
                    ProgressView()
                } else if (readError != nil) {
                    Text("Failed to read VO2 max: \(readError ?? "")")
                        .foregroundColor(.red)
                } else {
                    VStack(alignment: .leading) {
                        Text("VO2 max for last 7 days:")
                        Text("- Average \(vo2MaxAvg.formatted()) mL/(kg·min)")
                        Text("- Min \(vo2MaxMin.formatted()) mL/(kg·min)")
                        Text("- Max \(vo2MaxMax.formatted()) mL/(kg·min)")
                    }
                }
                
                Text("Write VO2 max")
                    .font(.caption)
                TextField("Enter VO2 max in mL/(kg·min)...", text: $inputVO2Max)
                    .padding(.horizontal)
                if (isWriting) {
                    ProgressView()
                } else {
                    if (writeError != nil) {
                        Text("Failed to write VO2 max: \(writeError ?? "")")
                            .foregroundColor(.red)
                    }
                    
                    Button("Write VO2 max") {
                        writeVO2Max()
                    }
                }
            }
        }
        .navigationTitle("VO2 max")
        .onAppear {
            loadVO2Max()
        }
    }
    
    private func loadVO2Max() {
        Task {
            isLoading = true
            do {
                let aggregated = try await health.aggregateVO2Max(
                    startTime: Calendar.current.date(byAdding: .day, value: -7, to: Date.now)!,
                    endTime: Date.now
                )
                vo2MaxAvg = aggregated.avg
                vo2MaxMin = aggregated.min
                vo2MaxMax = aggregated.max
            } catch {
                readError = error.localizedDescription
            }
            isLoading = false
        }
    }
    
    private func writeVO2Max() {
        let vo2Max = Double(inputVO2Max)
        if (vo2Max == nil) {
            writeError = "Can't convert VO2 max into Double"
            return
        }
        writeError = nil
        
        Task {
            isWriting = true
            do {
                try await health.writeData(records: [VO2MaxRecord(
                    time: Date.now.toKotlinInstant(),
                    vo2Max: vo2Max!,
                    measurementMethod: VO2MaxRecord.MeasurementMethod.other,
                    metadata: generateManualEntryMetadata()
                )])
                inputVO2Max = ""
                loadVO2Max()
            } catch {
                writeError = error.localizedDescription
            }
            isWriting = false
        }
    }
}

#Preview {
    VO2MaxView()
}

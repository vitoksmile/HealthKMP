import SwiftUI
import HealthKMP

struct HeartRateVariabilityView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var hrvAvg: Double = 0
    @State private var hrvMin: Double = 0
    @State private var hrvMax: Double = 0
    @State private var readError: String? = nil
    
    @State private var isWriting: Bool = false
    @State private var inputHrv: String = Double.random(in: 20..<100).formatted()
    @State private var writeError: String? = nil
    
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                if (isLoading) {
                    ProgressView()
                } else if (readError != nil) {
                    Text("Failed to read HRV: \(readError ?? "")")
                        .foregroundColor(.red)
                } else {
                    VStack(alignment: .leading) {
                        Text("HRV for last 7 days:")
                        Text("- Average \(hrvAvg.formatted()) ms")
                        Text("- Min \(hrvMin.formatted()) ms")
                        Text("- Max \(hrvMax.formatted()) ms")
                    }
                }
                
                Text("Write HRV")
                    .font(.caption)
                TextField("Enter HRV in ms...", text: $inputHrv)
                    .padding(.horizontal)
                if (isWriting) {
                    ProgressView()
                } else {
                    if (writeError != nil) {
                        Text("Failed to write HRV: \(writeError ?? "")")
                            .foregroundColor(.red)
                    }
                    
                    Button("Write HRV") {
                        writeHrv()
                    }
                }
            }
        }
        .navigationTitle("HRV")
        .onAppear {
            loadHrv()
        }
    }
    
    private func loadHrv() {
        Task {
            isLoading = true
            do {
                let records = try await health.readData(
                    startTime: Calendar.current.date(byAdding: .day, value: -7, to: Date.now)!,
                    endTime: Date.now,
                    type: HealthDataTypeHeartRateVariability()
                ) as! [HeartRateVariabilityRecord]
                let values = records.map { $0.heartRateVariabilityMillis }
                if !values.isEmpty {
                    hrvAvg = values.reduce(0, +) / Double(values.count)
                    hrvMin = values.min() ?? 0
                    hrvMax = values.max() ?? 0
                }
            } catch {
                readError = error.localizedDescription
            }
            isLoading = false
        }
    }
    
    private func writeHrv() {
        let hrv = Double(inputHrv)
        if (hrv == nil) {
            writeError = "Can't convert HRV into Double"
            return
        }
        writeError = nil
        
        Task {
            isWriting = true
            do {
                try await health.writeData(records: [HeartRateVariabilityRecord(
                    time: Date.now.toKotlinInstant(),
                    heartRateVariabilityMillis: hrv!,
                    metadata: generateManualEntryMetadata()
                )])
                inputHrv = ""
                loadHrv()
            } catch {
                writeError = error.localizedDescription
            }
            isWriting = false
        }
    }
}

#Preview {
    HeartRateVariabilityView()
}

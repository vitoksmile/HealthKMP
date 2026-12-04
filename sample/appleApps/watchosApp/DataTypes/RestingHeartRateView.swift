import SwiftUI
import HealthKMP

struct RestingHeartRateView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var avg: Int64 = 0
    @State private var min: Int64 = 0
    @State private var max: Int64 = 0
    @State private var readError: String? = nil
    
    @State private var isWriting: Bool = false
    @State private var inputValue: String = Int.random(in: 40..<120).formatted()
    @State private var writeError: String? = nil
    
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                if (isLoading) {
                    ProgressView()
                } else if (readError != nil) {
                    Text("Failed to read resting heart rate: \(readError ?? "")")
                        .foregroundColor(.red)
                } else {
                    VStack(alignment: .leading) {
                        Text("Resting heart rate for last 14 days:")
                        Text("- Average \(avg)")
                        Text("- Min \(min)")
                        Text("- Max \(max)")
                    }
                }
                
                Text("Write resting heart rate")
                    .font(.caption)
                TextField("Enter resting heart rate here...", text: $inputValue)
                    .padding(.horizontal)
                    .onChange(of: $inputValue) { oldValue, newValue in
                        let filtered = newValue.filter { $0.isNumber }
                        if filtered != newValue {
                            self.inputValue = filtered
                        }
                    }
                if (isWriting) {
                    ProgressView()
                } else {
                    if (writeError != nil) {
                        Text("Failed to write resting heart rate: \(writeError ?? "")")
                            .foregroundColor(.red)
                    }
                    
                    Button("Write resting heart rate") {
                        writeRestingHeartRate()
                    }
                }
            }
        }
        .navigationTitle("Resting heart rate")
        .onAppear {
            loadRestingHeartRate()
        }
    }
    
    private func loadRestingHeartRate() {
        Task {
            isLoading = true
            do {
                let aggregated = try await health.aggregate(
                    startTime: Calendar.current.date(byAdding: .day, value: -7, to: Date.now)!,
                    endTime: Date.now,
                    type: HealthDataTypeRestingHeartRate()
                )
                let record = aggregated as! RestingHeartRateAggregatedRecord
                avg = record.avg
                min = record.min
                max = record.max
            } catch {
                readError = error.localizedDescription
            }
            isLoading = false
        }
    }
    
    private func writeRestingHeartRate() {
        let bpm = Int32(inputValue)
        if (bpm == nil) {
            writeError = "Can't convert resting heart rate into Int32"
            return
        }
        writeError = nil
        
        Task {
            isWriting = true
            do {
                try await health.writeData(records: [RestingHeartRateRecord(
                    time: Date.now.toKotlinInstant(),
                    beatsPerMinute: bpm!,
                    metadata: generateManualEntryMetadata(),
                )])
                inputValue = ""
                loadRestingHeartRate()
            } catch {
                writeError = error.localizedDescription
            }
            isWriting = false
        }
    }
}

#Preview {
    RestingHeartRateView()
}

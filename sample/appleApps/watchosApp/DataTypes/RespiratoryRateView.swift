import SwiftUI
import HealthKMP

struct RespiratoryRateView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var rateAvg: Double = 0
    @State private var rateMin: Double = 0
    @State private var rateMax: Double = 0
    @State private var readError: String? = nil
    
    @State private var isWriting: Bool = false
    @State private var inputRate: String = Double.random(in: 12..<20).formatted()
    @State private var writeError: String? = nil
    
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                if (isLoading) {
                    ProgressView()
                } else if (readError != nil) {
                    Text("Failed to read respiratory rate: \(readError ?? "")")
                        .foregroundColor(.red)
                } else {
                    VStack(alignment: .leading) {
                        Text("Respiratory rate for last 7 days:")
                        Text("- Average \(rateAvg.formatted()) breaths/min")
                        Text("- Min \(rateMin.formatted()) breaths/min")
                        Text("- Max \(rateMax.formatted()) breaths/min")
                    }
                }
                
                Text("Write respiratory rate")
                    .font(.caption)
                TextField("Enter respiratory rate in breaths/min...", text: $inputRate)
                    .padding(.horizontal)
                if (isWriting) {
                    ProgressView()
                } else {
                    if (writeError != nil) {
                        Text("Failed to write respiratory rate: \(writeError ?? "")")
                            .foregroundColor(.red)
                    }
                    
                    Button("Write respiratory rate") {
                        writeRate()
                    }
                }
            }
        }
        .navigationTitle("Respiratory rate")
        .onAppear {
            loadRate()
        }
    }
    
    private func loadRate() {
        Task {
            isLoading = true
            do {
                let aggregated = try await health.aggregateRespiratoryRate(
                    startTime: Calendar.current.date(byAdding: .day, value: -7, to: Date.now)!,
                    endTime: Date.now
                )
                rateAvg = aggregated.avg
                rateMin = aggregated.min
                rateMax = aggregated.max
            } catch {
                readError = error.localizedDescription
            }
            isLoading = false
        }
    }
    
    private func writeRate() {
        let rate = Double(inputRate)
        if (rate == nil) {
            writeError = "Can't convert respiratory rate into Double"
            return
        }
        writeError = nil
        
        Task {
            isWriting = true
            do {
                try await health.writeData(records: [RespiratoryRateRecord(
                    time: Date.now.toKotlinInstant(),
                    rate: rate!,
                    metadata: generateManualEntryMetadata()
                )])
                inputRate = ""
                loadRate()
            } catch {
                writeError = error.localizedDescription
            }
            isWriting = false
        }
    }
}

#Preview {
    RespiratoryRateView()
}

import SwiftUI
import HealthKMP

struct RestingHeartRateView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var avg: Int64 = 0
    @State private var min: Int64 = 0
    @State private var max: Int64 = 0
    @State private var readError: String? = nil
    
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
}

#Preview {
    RestingHeartRateView()
}

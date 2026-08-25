import SwiftUI
import HealthKMP

struct HydrationView : View {
    
    @Environment(\.healthManager) private var health
    
    @State private var isLoading: Bool = false
    @State private var volume: Double = 0.0
    @State private var readError: String? = nil
    
    @State private var isWriting: Bool = false
    @State private var inputVolume: String = Double.random(in: 0.2..<1.0).formatted()
    @State private var writeError: String? = nil
    
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                if (isLoading) {
                    ProgressView()
                } else if (readError != nil) {
                    Text("Failed to read hydration: \(readError ?? "")")
                        .foregroundColor(.red)
                } else {
                    Text("\(volume.formatted()) L for last 7 days")
                }
                
                Text("Write hydration")
                    .font(.caption)
                TextField("Enter volume in L...", text: $inputVolume)
                    .padding(.horizontal)
                
                if (isWriting) {
                    ProgressView()
                } else {
                    if (writeError != nil) {
                        Text("Failed to write hydration: \(writeError ?? "")")
                            .foregroundColor(.red)
                    }
                    
                    Button("Write hydration") {
                        writeHydration()
                    }
                }
            }
        }
        .navigationTitle("Hydration")
        .onAppear {
            loadHydration()
        }
    }
    
    private func loadHydration() {
        Task {
            isLoading = true
            do {
                let aggregated = try await health.aggregateHydration(
                    startTime: Calendar.current.date(byAdding: .day, value: -7, to: Date.now)!,
                    endTime: Date.now
                )
                volume = aggregated.totalVolume.inLiters
            } catch {
                readError = error.localizedDescription
            }
            isLoading = false
        }
    }
    
    private func writeHydration() {
        let volVal = Double(inputVolume)
        if (volVal == nil) {
            writeError = "Can't convert volume into Double"
            return
        }
        writeError = nil
        
        Task {
            isWriting = true
            do {
                try await health.writeData(records: [HydrationRecord(
                    startTime: Calendar.current.date(byAdding: .hour, value: -1, to: Date.now)!.toKotlinInstant(),
                    endTime: Date.now.toKotlinInstant(),
                    volume: VolumeKt.liters(volVal!),
                    metadata: generateManualEntryMetadata(),
                )])
                inputVolume = ""
                loadHydration()
            } catch {
                writeError = error.localizedDescription
            }
            isWriting = false
        }
    }
}

#Preview {
    HydrationView()
}

import SwiftUI
import Shared

@main
struct iOSApp: App {
    init() {
        KoinInitializer().startKoin()
    }
    
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
